import java.util.Scanner;
public class Employee {
    int id;
    String name;
    double salary;
    double bonus;
    double totalSalary;
    public static void main(String[] args) {
        Employee emp1 = new Employee();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the ID of the employee:");
        emp1.id = sc.nextInt();
        System.out.println("Enter the salary of the employee:");
        emp1.salary = sc.nextDouble();
        System.out.println("Enter the bonus of the employee:");
        emp1.bonus = sc.nextDouble();
        emp1.totalSalary = emp1.salary + emp1.bonus;
        System.out.println("Employee ID: " + emp1.id);
        System.out.println("Employee Salary: " + emp1.salary);
        System.out.println("Employee Bonus: " + emp1.bonus);
        System.out.println("Employee Total Salary: " + emp1.totalSalary);
        //calculate the total salary of the employee by adding the salary and bonus and display it to the user.

    }
    
}
