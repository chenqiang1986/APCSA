import java.util.ArrayList;

public class RepeatCounter {

    public static int countRepeats(ArrayList<Integer> nums) {
        int count = 0;
        for (int i = 1; i < nums.size(); i++) {
            if (nums.get(i).equals(nums.get(i - 1))) {
                count++;
            }
        }
        return count;
    }
}
