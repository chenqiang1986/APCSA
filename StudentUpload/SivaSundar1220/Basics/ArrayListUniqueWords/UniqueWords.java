import java.util.ArrayList;

public class UniqueWords {
    public static ArrayList<String> getUnique(ArrayList<String> words) {
        ArrayList<String> uniqueList = new ArrayList<String>();
        
        for (int i = 0; i < words.size(); i++) {
            String currentWord = words.get(i);
            
            if (uniqueList.contains(currentWord) == false) {
                uniqueList.add(currentWord);
            }
        }
        
        return uniqueList;
    }
}
