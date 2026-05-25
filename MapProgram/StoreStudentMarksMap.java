import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class StoreStudentMarksMap {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<String, Integer> studentMarks = new HashMap<>();

        System.out.print("How many students do you want to enter? ");
        int count = Integer.parseInt(scanner.nextLine().trim());
        for (int i = 0; i < count; i++) {
            System.out.print("Enter student name: ");
            String name = scanner.nextLine().trim();
            System.out.print("Enter marks: ");
            int marks = Integer.parseInt(scanner.nextLine().trim());
            studentMarks.put(name, marks);
        }

        System.out.println("\nStudent marks in HashMap:");
        for (Map.Entry<String, Integer> entry : studentMarks.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
        scanner.close();
    }
}
