import java.util.ArrayList;

public class WordList {

    public static int removeShortWords(ArrayList<String> words, int minLength) {
        int removed = 0;
        // Go backward so removing a word doesn't shift the ones still to check.
        for (int i = words.size() - 1; i >= 0; i--) {
            if (words.get(i).length() < minLength) {
                words.remove(i);
                removed++;
            }
        }
        return removed;
    }

    public static void main(String[] args) {
        ArrayList<String> words = new ArrayList<>();
        words.add("cat");
        words.add("horse");
        words.add("ox");
        words.add("tiger");
        System.out.println(removeShortWords(words, 4)); // 2
        System.out.println(words);                      // [horse, tiger]
    }
}
