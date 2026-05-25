import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input units consumed
        System.out.print("Enter the number of units consumed: ");
        double units = input.nextDouble();
        double billAmount = 0;
        if (units <= 100) {
            billAmount = units * 1.20;
        } else if (units <= 300) {
            billAmount = (100 * 1.20) + ((units - 100) * 2.00);
        } else {
            billAmount = (100 * 1.20) + (200 * 2.00) + ((units - 300) * 3.00);
        }

        System.out.println("Total Electricity Bill: $" + billAmount);
        
        input.close();
    }
}
