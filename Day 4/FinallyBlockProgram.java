public class FinallyBlockProgram {
    public static void main(String[] args) {
        try {
            int x = 10 / 0;
            System.out.println("Result: " + x);
        } catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException: " + e.getMessage());
        } finally {
            System.out.println("Finally block always executes even if exception occurs.");
        }
    }
}
