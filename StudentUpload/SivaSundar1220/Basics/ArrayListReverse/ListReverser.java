import java.util.ArrayList;

public class ListReverser {
    public static void reverse(ArrayList<String> items) {
        ArrayList<String> backwards = new ArrayList<String>();
        
        for (int i = items.size() - 1; i >= 0; i--) {
            backwards.add(items.get(i));
        }
        
        for (int i = 0; i < items.size(); i++) {
            items.set(i, backwards.get(i));
        }
    }
}
