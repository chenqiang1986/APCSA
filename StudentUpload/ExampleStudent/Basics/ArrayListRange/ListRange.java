import java.util.ArrayList;

public class ListRange {

    public static int getRange(ArrayList<Integer> nums) {
        int min = nums.get(0);
        int max = nums.get(0);
        for (int num : nums) {
            if (num < min) {
                min = num;
            }
            if (num > max) {
                max = num;
            }
        }
        return max - min;
    }
}
