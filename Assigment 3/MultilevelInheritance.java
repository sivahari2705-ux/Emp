public class MultilevelInheritance {
    static class Person {
        String name;
        Person(String name) { this.name = name; }
    }

    static class Employee extends Person {
        int empId;
        Employee(String name, int empId) { super(name); this.empId = empId; }
    }

    static class Manager extends Employee {
        String dept;
        Manager(String name, int empId, String dept) { super(name, empId); this.dept = dept; }
        void display() { System.out.println("Manager: " + name + ", ID: " + empId + ", Dept: " + dept); }
    }

    public static void main(String[] args) {
        Manager m = new Manager("Ramesh", 5001, "Sales");
        m.display();
    }
}
