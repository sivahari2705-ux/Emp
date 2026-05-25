import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CheckKeyExistsInHashMap {
    public static void main(String[] args) {
        Map<String, Integer> studentMarks = new HashMap<>();
        studentMarks.put("Alice", 85);
        studentMarks.put("Bob", 92);
        studentMarks.put("Charlie", 78);

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter student name to search: ");
        String name = scanner.nextLine().trim();

        if (studentMarks.containsKey(name)) {
            System.out.println(name + " exists with marks " + studentMarks.get(name));
        } else {
            System.out.println(name + " does not exist in the map.");
        }

        System.out.println("\nCurrent map contents:");
        for (Map.Entry<String, Integer> entry : studentMarks.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
        scanner.close();
    }
}
