import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class SetProgram {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== Set Program Menu ===");
            System.out.println("1. Duplicate removal with HashSet");
            System.out.println("2. Count unique characters in a string");
            System.out.println("3. Union of two sets");
            System.out.println("4. Intersection of two sets");
            System.out.println("5. Difference between two sets");
            System.out.println("6. Compare two HashSets for equality");
            System.out.println("7. Sort integers using TreeSet");
            System.out.println("8. Remove names starting with 'A'");
            System.out.println("9. Find duplicate elements in an integer array");
            System.out.println("10. Menu-driven Set operations (Add/Remove/Search/Display)");
            System.out.println("11. Exit");
            System.out.print("Choose an option (1-11): ");

            int option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1:
                    duplicateRemovalDemo();
                    break;
                case 2:
                    countUniqueCharacters(scanner);
                    break;
                case 3:
                    unionDemo();
                    break;
                case 4:
                    intersectionDemo();
                    break;
                case 5:
                    differenceDemo();
                    break;
                case 6:
                    equalityDemo();
                    break;
                case 7:
                    treeSetSortDemo();
                    break;
                case 8:
                    removeNamesStartingWithADemo();
                    break;
                case 9:
                    findDuplicateArrayElementsDemo();
                    break;
                case 10:
                    menuDrivenSetProgram(scanner);
                    break;
                case 11:
                    running = false;
                    System.out.println("Exiting program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose between 1 and 11.");
            }
        }

        scanner.close();
    }

    private static void duplicateRemovalDemo() {
        System.out.println("\n-- Duplicate Removal with HashSet --");
        Set<String> items = new HashSet<>();
        items.add("apple");
        items.add("banana");
        items.add("apple");
        items.add("orange");
        items.add("banana");

        System.out.println("Added values: apple, banana, apple, orange, banana");
        System.out.println("HashSet contents after duplicate removal: " + items);
    }

    private static void countUniqueCharacters(Scanner scanner) {
        System.out.println("\n-- Count Unique Characters in a String --");
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        Map<Character, Integer> frequencyMap = new HashMap<>();
        Set<Character> uniqueChars = new HashSet<>();

        for (char ch : input.toCharArray()) {
            uniqueChars.add(ch);
            frequencyMap.put(ch, frequencyMap.getOrDefault(ch, 0) + 1);
        }

        System.out.println("Unique characters count: " + uniqueChars.size());
        System.out.println("Character frequencies: " + frequencyMap);
    }

    private static void unionDemo() {
        System.out.println("\n-- Union of Two Sets --");
        Set<Integer> setA = new HashSet<>();
        Set<Integer> setB = new HashSet<>();
        setA.add(1);
        setA.add(2);
        setA.add(3);
        setB.add(3);
        setB.add(4);
        setB.add(5);

        Set<Integer> union = new HashSet<>(setA);
        union.addAll(setB);

        System.out.println("Set A: " + setA);
        System.out.println("Set B: " + setB);
        System.out.println("Union: " + union);
    }

    private static void intersectionDemo() {
        System.out.println("\n-- Intersection of Two Sets --");
        Set<Integer> setA = new HashSet<>();
        Set<Integer> setB = new HashSet<>();
        setA.add(1);
        setA.add(2);
        setA.add(3);
        setB.add(2);
        setB.add(3);
        setB.add(4);

        Set<Integer> intersection = new HashSet<>(setA);
        intersection.retainAll(setB);

        System.out.println("Set A: " + setA);
        System.out.println("Set B: " + setB);
        System.out.println("Intersection: " + intersection);
    }

    private static void differenceDemo() {
        System.out.println("\n-- Difference Between Two Sets --");
        Set<Integer> setA = new HashSet<>();
        Set<Integer> setB = new HashSet<>();
        setA.add(1);
        setA.add(2);
        setA.add(3);
        setB.add(2);
        setB.add(4);

        Set<Integer> difference = new HashSet<>(setA);
        difference.removeAll(setB);

        System.out.println("Set A: " + setA);
        System.out.println("Set B: " + setB);
        System.out.println("A - B: " + difference);
    }

    private static void equalityDemo() {
        System.out.println("\n-- Check Whether Two Sets are Equal --");
        Set<String> setA = new HashSet<>();
        Set<String> setB = new HashSet<>();
        setA.add("apple");
        setA.add("banana");
        setB.add("banana");
        setB.add("apple");

        boolean isEqual = setA.equals(setB);
        System.out.println("Set A: " + setA);
        System.out.println("Set B: " + setB);
        System.out.println("Are the two sets equal? " + isEqual);
    }

    private static void treeSetSortDemo() {
        System.out.println("\n-- Sort Elements Using TreeSet --");
        Set<Integer> numbers = new TreeSet<>();
        numbers.add(23);
        numbers.add(5);
        numbers.add(100);
        numbers.add(42);
        numbers.add(5);

        System.out.println("Inserted random integers: 23, 5, 100, 42, 5");
        System.out.println("Sorted TreeSet output: " + numbers);
    }

    private static void removeNamesStartingWithADemo() {
        System.out.println("\n-- Remove Elements Starting with 'A' --");
        Set<String> names = new HashSet<>();
        names.add("Alice");
        names.add("Bob");
        names.add("Andrew");
        names.add("Charlie");

        System.out.println("Original names: " + names);
        names.removeIf(name -> name.startsWith("A"));
        System.out.println("Names after removing those starting with 'A': " + names);
    }

    private static void findDuplicateArrayElementsDemo() {
        System.out.println("\n-- Find Duplicate Elements in Array Using Set --");
        int[] values = {2, 5, 3, 2, 8, 5, 9};
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new HashSet<>();

        for (int value : values) {
            if (!seen.add(value)) {
                duplicates.add(value);
            }
        }

        System.out.println("Array values: ");
        for (int value : values) {
            System.out.print(value + " ");
        }
        System.out.println();
        System.out.println("Duplicate elements found: " + duplicates);
    }

    private static void menuDrivenSetProgram(Scanner scanner) {
        Set<String> stringSet = new HashSet<>();
        boolean menuRunning = true;

        while (menuRunning) {
            System.out.println("\n-- Menu-Driven Set Program --");
            System.out.println("1. Add element");
            System.out.println("2. Remove element");
            System.out.println("3. Search element");
            System.out.println("4. Display all elements");
            System.out.println("5. Back to main menu");
            System.out.print("Choose an option (1-5): ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to add: ");
                    String addValue = scanner.nextLine();
                    if (stringSet.add(addValue)) {
                        System.out.println(addValue + " was added.");
                    } else {
                        System.out.println(addValue + " is already in the set.");
                    }
                    break;
                case 2:
                    System.out.print("Enter value to remove: ");
                    String removeValue = scanner.nextLine();
                    if (stringSet.remove(removeValue)) {
                        System.out.println(removeValue + " was removed.");
                    } else {
                        System.out.println(removeValue + " not found in the set.");
                    }
                    break;
                case 3:
                    System.out.print("Enter value to search for: ");
                    String searchValue = scanner.nextLine();
                    if (stringSet.contains(searchValue)) {
                        System.out.println(searchValue + " is present in the set.");
                    } else {
                        System.out.println(searchValue + " is not present in the set.");
                    }
                    break;
                case 4:
                    System.out.println("Current set elements: " + stringSet);
                    break;
                case 5:
                    menuRunning = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose between 1 and 5.");
            }
        }
    }
}
