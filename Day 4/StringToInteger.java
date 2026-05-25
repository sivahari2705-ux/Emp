public class StringToInteger {
    public static void main(String[] args) {
        String s = "ABC";
        try {
            int val = Integer.parseInt(s);
            System.out.println(val);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format");
        }
    }
}
