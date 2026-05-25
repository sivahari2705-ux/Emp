package EmployeeManagementProject;

import java.util.Scanner;

public class EmployeeView {
    Scanner sc = new Scanner(System.in);

    void showMenu() {
        System.out.println("\n--- Employee Management Menu ---");
        System.out.println("1. Display Employees");
        System.out.println("2. Search Employee");
        System.out.println("3. Assign Employee");
        System.out.println("4. Release Employee");
        System.out.println("5. Exit");
    }

    int getChoice() {
        System.out.print("Enter choice: ");
        while (!sc.hasNextInt()) {
            sc.nextLine();
            System.out.print("Enter choice: ");
        }
        int choice = sc.nextInt();
        return choice;
    }

    String getName(String msg) {
        sc.nextLine();
        System.out.print(msg);
        return sc.nextLine();
    }

    void displayEmployees(Employee[] employees, int count) {
        System.out.println("\nEmployees:");
        for (int i = 0; i < count; i++) {
            System.out.println(employees[i].id + " - " + employees[i].name + " - " +
                    (employees[i].assigned ? "Assigned" : "Available"));
        }
    }

    void showMessage(String msg) {
        System.out.println(msg);
    }
}
