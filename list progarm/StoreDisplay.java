import java.util.ArrayList;

public class StoreDisplay {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Amit");
        names.add("Priya");
        names.add("Ravi");
        names.add("Sneha");
        names.add("Karan");

        for (String name : names) {
            System.out.println(name);
        }
    }
}
