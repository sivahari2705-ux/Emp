public class EmployeeSalary {
    static class Employee {
        double calculateSalary() { return 0; }
    }

    static class FullTimeEmployee extends Employee {
        double basic = 30000;
        @Override
        double calculateSalary() { return basic + 5000; }
    }

    static class PartTimeEmployee extends Employee {
        double hours = 80;
        double rate = 200;
        @Override
        double calculateSalary() { return hours * rate; }
    }

    public static void main(String[] args) {
        Employee e1 = new FullTimeEmployee();
        Employee e2 = new PartTimeEmployee();
        System.out.println("Full-time salary: " + e1.calculateSalary());
        System.out.println("Part-time salary: " + e2.calculateSalary());
    }
}
