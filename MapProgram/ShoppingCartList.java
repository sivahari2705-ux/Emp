import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ShoppingCartList {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> products = new ArrayList<>();
        List<Double> prices = new ArrayList<>();

        while (true) {
            System.out.println("\n1. Add product");
            System.out.println("2. Display products");
            System.out.println("3. Calculate total bill");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            int option = Integer.parseInt(scanner.nextLine().trim());

            if (option == 0) {
                break;
            }
            switch (option) {
                case 1 -> {
                    System.out.print("Enter product name: ");
                    products.add(scanner.nextLine().trim());
                    System.out.print("Enter product price: ");
                    double price = Double.parseDouble(scanner.nextLine().trim());
                    prices.add(price);
                    System.out.println("Product added.");
                }
                case 2 -> {
                    System.out.println("Cart contents:");
                    for (int i = 0; i < products.size(); i++) {
                        System.out.println((i + 1) + ". " + products.get(i) + " - " + prices.get(i));
                    }
                }
                case 3 -> {
                    double total = 0;
                    for (double price : prices) {
                        total += price;
                    }
                    System.out.println("Total bill = " + total);
                }
                default -> System.out.println("Invalid option.");
            }
        }
        scanner.close();
    }
}
