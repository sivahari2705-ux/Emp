import java.util.Arrays;
import java.util.List;

public class CountEvenOdd {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(10, 15, 22, 33, 40, 51);
        int even = 0, odd = 0;
        for (int n : nums) {
            if (n % 2 == 0) even++; else odd++;
        }
        System.out.println("Even: " + even + ", Odd: " + odd);
    }
}
