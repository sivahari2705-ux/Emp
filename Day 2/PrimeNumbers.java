import java.util.Scanner;

public class PrimeNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();

        // Loop through every number from 2 to N
        for (int i = 2; i <= n; i++) {
            boolean isPrime = true;

            // Check if anyone can divide 'i'
            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    isPrime = false; // Found a divider
                    break;           // Stop checking
                }
            }

            // If no divider was found, print it
            if (isPrime) {
                System.out.print(i + " ");
            }
        }
    }
}
