import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

public class RemoveDuplicates {
    public static void main(String[] args) {
        List<Integer> input = new ArrayList<>();
        input.add(5);
        input.add(2);
        input.add(5);
        input.add(7);
        input.add(2);
        input.add(9);

        LinkedHashSet<Integer> set = new LinkedHashSet<>(input);
        List<Integer> withoutDuplicates = new ArrayList<>(set);

        System.out.println("Original: " + input);
        System.out.println("Without duplicates: " + withoutDuplicates);
    }
}
