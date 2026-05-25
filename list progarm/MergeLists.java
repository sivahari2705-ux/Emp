import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeLists {
    public static void main(String[] args) {
        List<String> list1 = Arrays.asList("a", "b", "c");
        List<String> list2 = Arrays.asList("d", "e");

        List<String> merged = new ArrayList<>();
        merged.addAll(list1);
        merged.addAll(list2);

        System.out.println("Merged: " + merged);
    }
}
