import java.util.Scanner;

public class StudentManagement {
    public static void main(String[] args) {
        int rollno;
        int m1,m2,m3;
        int total;
        double percentage;
        String name;
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the name of the student:");
        name = sc.nextLine();
        System.out.println("Enter the roll:");
        rollno = sc.nextInt();
        System.out.println("Enter the marks of the student in three subjects:");
        m1 = sc.nextInt();
        m2 = sc.nextInt();
        m3 = sc.nextInt();
        total = m1 + m2 + m3;
        percentage = (double) total / 3;
        System.out.println("Name: " + name);
        System.out.println("Roll: " + rollno);
        System.out.println("Total Marks: " + total);
        System.out.println("Percentage: " + percentage);
    }
}