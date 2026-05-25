import java.util.Arrays;
import java.util.List;

public class SecondLargest {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(45, 67, 23, 67, 89, 12);
        Integer max = null, second = null;
        for (int n : nums) {
            if (max == null || n > max) {
                second = max;
                max = n;
            } else if ((second == null || n > second) && n != max) {
                second = n;
            }
        }
        System.out.println("Max: " + max + ", Second Max: " + second);
    }
}
