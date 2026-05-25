import java.util.Scanner;
public class Division {
    public static void main(String[] args) {
        //arithmetic exception using try catch block
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int num1 = scanner.nextInt();
        System.out.print("Enter the second number: ");
        int num2 = scanner.nextInt();
        try {
            int result = num1 / num2;
            System.out.println("The result of " + num1 + " divided by " + num2 + " is: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        }
    }
}
