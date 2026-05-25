import java.util.Scanner;

public class Reversenumber {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a 3-digit number: ");
        int number = input.nextInt();
        int firstDigit = number / 100;         
        int secondDigit = (number / 10) % 10;  
        int thirdDigit = number % 10;          
        int reversedNumber = (thirdDigit * 100) + (secondDigit * 10) + firstDigit;
        System.out.println("Reversed Number: " + reversedNumber);
        input.close();
    }
}
