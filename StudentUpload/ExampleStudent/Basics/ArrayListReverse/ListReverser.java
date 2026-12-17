import java.util.ArrayList;

public class ListReverser {

    public static void reverse(ArrayList<String> items) {
        // Swap matching items from the two ends, stopping at the middle.
        for (int i = 0; i < items.size() / 2; i++) {
            int j = items.size() - 1 - i;
            String temp = items.get(i);
            items.set(i, items.get(j));
            items.set(j, temp);
        }
    }
}
