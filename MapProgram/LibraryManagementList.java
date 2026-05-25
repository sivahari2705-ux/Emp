import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LibraryManagementList {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> books = new ArrayList<>();

        while (true) {
            System.out.println("\n1. Add book");
            System.out.println("2. Remove book");
            System.out.println("3. Search book");
            System.out.println("4. Display all books");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            int option = Integer.parseInt(scanner.nextLine().trim());

            if (option == 0) {
                break;
            }
            switch (option) {
                case 1 -> {
                    System.out.print("Enter book title: ");
                    books.add(scanner.nextLine().trim());
                    System.out.println("Book added.");
                }
                case 2 -> {
                    System.out.print("Enter book title to remove: ");
                    String book = scanner.nextLine().trim();
                    if (books.remove(book)) {
                        System.out.println("Book removed.");
                    } else {
                        System.out.println("Book not found.");
                    }
                }
                case 3 -> {
                    System.out.print("Enter book title to search: ");
                    String book = scanner.nextLine().trim();
                    if (books.contains(book)) {
                        System.out.println("Book found.");
                    } else {
                        System.out.println("Book not found.");
                    }
                }
                case 4 -> {
                    System.out.println("Books in library:");
                    for (String book : books) {
                        System.out.println(book);
                    }
                }
                default -> System.out.println("Invalid option.");
            }
        }
        scanner.close();
    }
}
