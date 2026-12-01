# Questions

One Markdown file per question. Use folders to group them (any depth):

```
Questions/
  Basics/
    AddTwoNumbers.md        -> question ID: Basics/AddTwoNumbers
  Unit2_Objects/
    Strings/
      Reverse.md            -> question ID: Unit2_Objects/Strings/Reverse
```

## Adding a question

1. Write `Questions/<ID>.md`. Say exactly which class and method signatures the student must write, and where to save the file (`StudentUpload/<YourName>/<ID>/<ClassName>.java`). Write that path exactly like this, inside backticks or a code block: the question site turns each such path into a **Submit** button with the student's name filled in.
2. Write the grader at `GradingSystem/graders/<ID>/QuestionGrader.java` (see [../GradingSystem/README.md](../GradingSystem/README.md)).
3. Test it with a reference solution: `GradingSystem/grade.sh ExampleStudent <ID>`.

Use folder and file names without spaces.
