import java.util.ArrayList;
import java.util.List;

public class ReverseList {
    public static void main(String[] args) {
        List<String> items = new ArrayList<>();
        items.add("one"); items.add("two"); items.add("three"); items.add("four");

        List<String> reversed = new ArrayList<>();
        for (int i = items.size() - 1; i >= 0; i--) {
            reversed.add(items.get(i));
        }

        System.out.println("Original: " + items);
        System.out.println("Reversed: " + reversed);
    }
}
