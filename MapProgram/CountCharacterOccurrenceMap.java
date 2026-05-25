import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class CountCharacterOccurrenceMap {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a word or phrase: ");
        String text = scanner.nextLine();

        Map<Character, Integer> charCount = new LinkedHashMap<>();
        for (char ch : text.toCharArray()) {
            if (ch == ' ') {
                continue;
            }
            charCount.put(ch, charCount.getOrDefault(ch, 0) + 1);
        }

        System.out.println("\nCharacter occurrence count:");
        for (Map.Entry<Character, Integer> entry : charCount.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
        scanner.close();
    }
}
