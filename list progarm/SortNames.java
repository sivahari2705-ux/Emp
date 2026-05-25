import java.util.ArrayList;
import java.util.Collections;

public class SortNames {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Zara"); names.add("Aman"); names.add("Priya"); names.add("Bhavya");

        Collections.sort(names);
        System.out.println("Sorted names: " + names);
    }
}
