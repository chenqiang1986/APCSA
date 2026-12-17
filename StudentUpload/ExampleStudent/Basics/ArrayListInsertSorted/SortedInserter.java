import java.util.ArrayList;

public class SortedInserter {

    public static void insertSorted(ArrayList<Integer> nums, int value) {
        int i = 0;
        while (i < nums.size() && nums.get(i) < value) {
            i++;
        }
        nums.add(i, value);
    }
}
