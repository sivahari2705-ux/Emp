import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class PhonebookApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<String, String> phonebook = new HashMap<>();

        while (true) {
            System.out.println("\n1. Add contact");
            System.out.println("2. Search contact");
            System.out.println("3. Display all contacts");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            int option = Integer.parseInt(scanner.nextLine().trim());

            if (option == 0) {
                break;
            }
            switch (option) {
                case 1 -> {
                    System.out.print("Enter name: ");
                    String name = scanner.nextLine().trim();
                    System.out.print("Enter phone number: ");
                    String phone = scanner.nextLine().trim();
                    phonebook.put(name, phone);
                    System.out.println("Contact added.");
                }
                case 2 -> {
                    System.out.print("Enter name to search: ");
                    String name = scanner.nextLine().trim();
                    if (phonebook.containsKey(name)) {
                        System.out.println(name + " -> " + phonebook.get(name));
                    } else {
                        System.out.println("Contact not found.");
                    }
                }
                case 3 -> {
                    System.out.println("Phonebook entries:");
                    for (Map.Entry<String, String> entry : phonebook.entrySet()) {
                        System.out.println(entry.getKey() + " -> " + entry.getValue());
                    }
                }
                default -> System.out.println("Invalid option.");
            }
        }
        scanner.close();
    }
}
