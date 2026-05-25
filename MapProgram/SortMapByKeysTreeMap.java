import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class SortMapByKeysTreeMap {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<String, Integer> randomData = new HashMap<>();

        System.out.print("How many entries do you want to insert? ");
        int count = Integer.parseInt(scanner.nextLine().trim());
        for (int i = 0; i < count; i++) {
            System.out.print("Enter key: ");
            String key = scanner.nextLine().trim();
            System.out.print("Enter value: ");
            int value = Integer.parseInt(scanner.nextLine().trim());
            randomData.put(key, value);
        }

        Map<String, Integer> sortedMap = new TreeMap<>(randomData);
        System.out.println("\nSorted map by keys:");
        for (Map.Entry<String, Integer> entry : sortedMap.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
        scanner.close();
    }
}
