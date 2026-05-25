import java.util.Arrays;
import java.util.List;

public class SearchElement {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(3, 8, 15, 23, 42);
        int target = 23;
        boolean found = false;
        for (int n : nums) {
            if (n == target) { found = true; break; }
        }
        System.out.println(target + (found ? " exists in the list." : " does not exist in the list."));
    }
}
