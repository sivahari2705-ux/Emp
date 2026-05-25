public class MultipleExceptionHandling {
    public static void main(String[] args) {
        int a = 10, b = 0;
        int[] arr = {1, 2, 3};
        try {
            int c = a / b;
            System.out.println("Division result: " + c);
            System.out.println("Array element: " + arr[5]);
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException caught: Division by zero.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException caught: Invalid array index.");
        }
    }
}
