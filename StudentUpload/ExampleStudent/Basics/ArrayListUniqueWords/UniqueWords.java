import java.util.ArrayList;

public class UniqueWords {

    public static ArrayList<String> getUnique(ArrayList<String> words) {
        ArrayList<String> unique = new ArrayList<>();
        for (String word : words) {
            if (!unique.contains(word)) {
                unique.add(word);
            }
        }
        return unique;
    }
}
