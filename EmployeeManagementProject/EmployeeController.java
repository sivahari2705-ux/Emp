package EmployeeManagementProject;

public class EmployeeController {
    Employee[] employees;
    int count;

    EmployeeController(int size) {
        employees = new Employee[size];
        count = 0;
    }

    void addEmployee(int id, String name) {
        if (count < employees.length) {
            employees[count++] = new Employee(id, name);
        }
    }

    Employee[] getEmployees() {
        return employees;
    }

    int getCount() {
        return count;
    }

    Employee findEmployee(String name) {
        for (int i = 0; i < count; i++) {
            if (employees[i].name.equalsIgnoreCase(name)) {
                return employees[i];
            }
        }
        return null;
    }

    String assignEmployee(String name) {
        Employee e = findEmployee(name);
        if (e == null) return "Employee Not Found";

        if (!e.assigned) {
            e.assigned = true;
            return "Employee Assigned Successfully";
        }
        return "Employee Already Assigned";
    }

    String releaseEmployee(String name) {
        Employee e = findEmployee(name);
        if (e == null) return "Employee Not Found";

        if (e.assigned) {
            e.assigned = false;
            return "Employee Released Successfully";
        }
        return "Employee was not assigned";
    }
}
