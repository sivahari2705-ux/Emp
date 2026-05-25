import java.util.Scanner;
public class Series {
    //1-2+3-4+5-6+7-8+9-10...N
    //all numbers in series divisible by 3 and multiple of 2
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of N:");
        int N = sc.nextInt();
        int sum = 0;
        for (int i = 1; i <= N; i++) {
            if (i % 3 == 0 && i % 2 == 0) {

                sum += i;
            }

        }
        System.out.println("Sum of numbers divisible by 3 and multiple of 2: " + sum);
    }
} 