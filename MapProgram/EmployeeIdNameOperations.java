import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class EmployeeIdNameOperations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<Integer, String> employees = new HashMap<>();

        while (true) {
            System.out.println("\n1. Add employee");
            System.out.println("2. Delete employee");
            System.out.println("3. Search employee by ID");
            System.out.println("4. Display all employees");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            int option = Integer.parseInt(scanner.nextLine().trim());

            if (option == 0) {
                break;
            }
            switch (option) {
                case 1 -> {
                    System.out.print("Enter employee ID: ");
                    int id = Integer.parseInt(scanner.nextLine().trim());
                    System.out.print("Enter employee name: ");
                    String name = scanner.nextLine().trim();
                    employees.put(id, name);
                    System.out.println("Employee added.");
                }
                case 2 -> {
                    System.out.print("Enter employee ID to delete: ");
                    int id = Integer.parseInt(scanner.nextLine().trim());
                    if (employees.remove(id) != null) {
                        System.out.println("Employee removed.");
                    } else {
                        System.out.println("Employee ID not found.");
                    }
                }
                case 3 -> {
                    System.out.print("Enter employee ID to search: ");
                    int id = Integer.parseInt(scanner.nextLine().trim());
                    if (employees.containsKey(id)) {
                        System.out.println("Employee found: " + employees.get(id));
                    } else {
                        System.out.println("Employee ID not found.");
                    }
                }
                case 4 -> {
                    System.out.println("Employee list:");
                    for (Map.Entry<Integer, String> entry : employees.entrySet()) {
                        System.out.println(entry.getKey() + " = " + entry.getValue());
                    }
                }
                default -> System.out.println("Invalid option.");
            }
        }
        scanner.close();
    }
}
