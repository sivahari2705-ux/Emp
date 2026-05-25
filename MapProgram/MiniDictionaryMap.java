import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MiniDictionaryMap {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<String, String> dictionary = new HashMap<>();

        System.out.print("How many words do you want to add? ");
        int count = Integer.parseInt(scanner.nextLine().trim());
        for (int i = 0; i < count; i++) {
            System.out.print("Enter word: ");
            String word = scanner.nextLine().trim();
            System.out.print("Enter meaning: ");
            String meaning = scanner.nextLine().trim();
            dictionary.put(word, meaning);
        }

        System.out.print("Enter a word to search meaning: ");
        String searchWord = scanner.nextLine().trim();
        if (dictionary.containsKey(searchWord)) {
            System.out.println(searchWord + " = " + dictionary.get(searchWord));
        } else {
            System.out.println("Word not found in dictionary.");
        }
        scanner.close();
    }
}
