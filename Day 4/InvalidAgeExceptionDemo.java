public class InvalidAgeExceptionDemo {
    public static void main(String[] args) {
        int age = 16;
        try {
            validateAge(age);
            System.out.println("Age is valid: " + age);
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }

    static void validateAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("InvalidAgeException: Age must be at least 18. Given: " + age);
        }
    }
}
