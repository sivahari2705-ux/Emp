package EmployeeManagementProject;

public class Employee {
    int id;
    String name;
    boolean assigned;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
        this.assigned = false;
    }
}
