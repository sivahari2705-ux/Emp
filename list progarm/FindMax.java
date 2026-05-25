import java.util.Arrays;
import java.util.List;

public class FindMax {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(12, 45, 7, 89, 34, 89, 23);
        int max = nums.get(0);
        for (int n : nums) {
            if (n > max) max = n;
        }
        System.out.println("Maximum: " + max);
    }
}
