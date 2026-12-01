// Renders Questions/*.md and turns every
// "StudentUpload/<YourName>/.../File.java" path into a one-click
// "create this file on GitHub" button, using the name the student saved.

const NAME_KEY = "apcsa.studentName";
const NAME_RE = /^[A-Za-z0-9_-]+$/;
const UPLOAD_RE = /StudentUpload\/<YourName>\/[^\s`"'<>]+\.java/g;

let config = null; // { repo, branch, questions: [{id, title}] }

const $ = (sel) => document.querySelector(sel);
const getName = () => localStorage.getItem(NAME_KEY) || "";

function setupNameForm() {
  const input = $("#name");
  const status = $("#name-status");
  input.value = getName();
  const showStatus = () => {
    status.textContent = getName() ? "Saved ✓" : "Enter your name to get submit links";
  };
  showStatus();
  $("#name-form").addEventListener("submit", (e) => {
    e.preventDefault();
    const v = input.value.trim();
    if (!NAME_RE.test(v)) { input.reportValidity(); return; }
    localStorage.setItem(NAME_KEY, v);
    showStatus();
    render();
  });
}

function buildNav() {
  const nav = $("#nav");
  nav.innerHTML = "";
  let lastGroup = null;
  for (const q of config.questions) {
    const group = q.id.includes("/") ? q.id.slice(0, q.id.lastIndexOf("/")) : "";
    if (group !== lastGroup) {
      const h = document.createElement("h4");
      h.textContent = group.replace(/\//g, " / ") || "Questions";
      nav.appendChild(h);
      lastGroup = group;
    }
    const a = document.createElement("a");
    a.href = "#" + q.id;
    a.textContent = q.title;
    a.dataset.id = q.id;
    nav.appendChild(a);
  }
  if (!config.questions.length) nav.innerHTML = '<p class="muted">No questions yet.</p>';
}

function currentId() {
  const id = decodeURIComponent(location.hash.slice(1));
  if (config.questions.some((q) => q.id === id)) return id;
  return config.questions.length ? config.questions[0].id : null;
}

function newFileUrl(path) {
  return `https://github.com/${config.repo}/new/${config.branch}?filename=${encodeURI(path)}`;
}

function blobUrl(path) {
  return `https://github.com/${config.repo}/blob/${config.branch}/${encodeURI(path)}`;
}

// Resolve a relative link in a question against the question's folder.
function fixLinks(root, id) {
  const base = new URL("Questions/" + id + ".md", "https://x/");
  for (const a of root.querySelectorAll("a[href]")) {
    const href = a.getAttribute("href");
    if (/^([a-z]+:|#|\/)/i.test(href)) continue;
    const resolved = new URL(href, base).pathname.slice(1);
    const qMatch = resolved.match(/^Questions\/(.+)\.md$/);
    if (qMatch && config.questions.some((q) => q.id === qMatch[1])) {
      a.href = "#" + qMatch[1];
    } else {
      a.href = blobUrl(resolved);
      a.target = "_blank";
    }
  }
}

function addSubmitButtons(root) {
  const name = getName();
  for (const code of root.querySelectorAll("code")) {
    const paths = code.textContent.match(UPLOAD_RE);
    if (!paths) continue;
    if (name) code.textContent = code.textContent.split("<YourName>").join(name);

    const anchor = code.closest("pre") || code.closest("p, li") || code;
    const box = document.createElement("div");
    box.className = "submit-box" + (name ? "" : " need-name");
    if (!name) {
      box.innerHTML = "<strong>Enter your name at the top of the page</strong> to get a submit button for this file.";
    } else {
      for (const p of [...new Set(paths)]) {
        const real = p.replace("<YourName>", name);
        const file = real.slice(real.lastIndexOf("/") + 1);
        const a = document.createElement("a");
        a.className = "submit-btn";
        a.href = newFileUrl(real);
        a.target = "_blank";
        a.rel = "noopener";
        a.textContent = `Submit ${file} on GitHub →`;
        box.appendChild(a);
        box.appendChild(document.createTextNode(" "));
      }
      const help = document.createElement("p");
      help.innerHTML =
        "Paste your code into the editor that opens, then click <b>Commit changes…</b>. " +
        "If GitHub asks, let it fork the repo, then click <b>Create pull request</b> to get graded.";
      box.appendChild(help);
    }
    anchor.after(box);
  }
}

async function render() {
  const id = currentId();
  for (const a of document.querySelectorAll("#nav a")) {
    a.classList.toggle("active", a.dataset.id === id);
  }
  const main = $("#content");
  if (!id) { main.innerHTML = '<p class="muted">No questions yet.</p>'; return; }
  try {
    const res = await fetch("Questions/" + encodeURI(id) + ".md", { cache: "no-cache" });
    if (!res.ok) throw new Error(res.status + " " + res.statusText);
    const md = await res.text();
    if (id !== currentId()) return; // user navigated away while loading
    main.innerHTML = marked.parse(md);
    fixLinks(main, id);
    addSubmitButtons(main);
    const q = config.questions.find((x) => x.id === id);
    document.title = (q ? q.title + " · " : "") + "APCSA Practice";
  } catch (err) {
    main.innerHTML = "";
    const p = document.createElement("p");
    p.textContent = "Could not load this question: " + err.message;
    main.appendChild(p);
  }
}

async function start() {
  setupNameForm();
  const res = await fetch("questions.json", { cache: "no-cache" });
  config = await res.json();
  buildNav();
  window.addEventListener("hashchange", () => { render(); window.scrollTo(0, 0); });
  render();
}

start().catch((err) => {
  $("#nav").textContent = "Failed to load questions: " + err.message;
});
