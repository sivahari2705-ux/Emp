import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayToList {
    public static void main(String[] args) {
        Integer[] arr = {1, 2, 3, 4, 5};
        List<Integer> list = new ArrayList<>(Arrays.asList(arr));
        System.out.println("Array: " + Arrays.toString(arr));
        System.out.println("List: " + list);
    }
}
