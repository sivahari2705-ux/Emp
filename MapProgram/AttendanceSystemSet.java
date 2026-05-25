import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class AttendanceSystemSet {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Set<Integer> attendance = new HashSet<>();

        while (true) {
            System.out.println("\n1. Mark student present");
            System.out.println("2. Display present roll numbers");
            System.out.println("3. Check roll number attendance");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            int option = Integer.parseInt(scanner.nextLine().trim());

            if (option == 0) {
                break;
            }
            switch (option) {
                case 1 -> {
                    System.out.print("Enter roll number: ");
                    int roll = Integer.parseInt(scanner.nextLine().trim());
                    attendance.add(roll);
                    System.out.println("Marked present: " + roll);
                }
                case 2 -> {
                    System.out.println("Present roll numbers:");
                    for (int roll : attendance) {
                        System.out.println(roll);
                    }
                }
                case 3 -> {
                    System.out.print("Enter roll number to check: ");
                    int roll = Integer.parseInt(scanner.nextLine().trim());
                    if (attendance.contains(roll)) {
                        System.out.println("Roll number " + roll + " is present.");
                    } else {
                        System.out.println("Roll number " + roll + " is absent.");
                    }
                }
                default -> System.out.println("Invalid option.");
            }
        }
        scanner.close();
    }
}
