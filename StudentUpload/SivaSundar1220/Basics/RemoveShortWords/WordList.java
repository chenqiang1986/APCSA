import java.util.ArrayList;

public class WordList {

    public static int removeShortWords(ArrayList<String> words, int minLength) {
        int removedCount = 0;

        for (int i = words.size() - 1; i >= 0; i--) {
            if (words.get(i).length() < minLength) {
                words.remove(i);
                removedCount++;
            }
        }

        return removedCount;
    }
}
