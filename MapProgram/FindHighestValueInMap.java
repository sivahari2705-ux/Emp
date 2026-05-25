import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class FindHighestValueInMap {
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

        String topStudent = null;
        int highestMarks = Integer.MIN_VALUE;
        for (Map.Entry<String, Integer> entry : studentMarks.entrySet()) {
            if (entry.getValue() > highestMarks) {
                highestMarks = entry.getValue();
                topStudent = entry.getKey();
            }
        }

        if (topStudent != null) {
            System.out.println("\nHighest marks: " + topStudent + " = " + highestMarks);
        } else {
            System.out.println("No students entered.");
        }
        scanner.close();
    }
}
