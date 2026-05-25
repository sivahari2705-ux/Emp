import java.util.Scanner;

public class TimeConverter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter total seconds: ");
        int totalSeconds = input.nextInt();
        int hours = totalSeconds / 3600;             
        int remainingSeconds = totalSeconds % 3600;  
        int minutes = remainingSeconds / 60;          
        int seconds = remainingSeconds % 60;         
                System.out.printf("%d seconds is equal to: %d hours, %d minutes, and %d seconds.%n", 
                          totalSeconds, hours, minutes, seconds);

        input.close();
    }
}
