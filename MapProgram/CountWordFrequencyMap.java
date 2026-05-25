import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CountWordFrequencyMap {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = scanner.nextLine().trim().toLowerCase();

        Map<String, Integer> wordFrequency = new HashMap<>();
        if (!sentence.isEmpty()) {
            String[] words = sentence.split("\\s+");
            for (String word : words) {
                wordFrequency.put(word, wordFrequency.getOrDefault(word, 0) + 1);
            }
        }

        System.out.println("\nWord frequency count:");
        for (Map.Entry<String, Integer> entry : wordFrequency.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
        scanner.close();
    }
}
