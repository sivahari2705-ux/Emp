public class StudentManagement {
    static class Student {
        String name;
        int rollNo;
        double marks;

        Student(String name, int rollNo, double marks) {
            this.name = name;
            this.rollNo = rollNo;
            this.marks = marks;
        }

        void display() {
            System.out.println("Name: " + name);
            System.out.println("Roll No: " + rollNo);
            System.out.println("Marks: " + marks);
        }
    }

    public static void main(String[] args) {
        Student s = new Student("Ravi", 12, 78.5);
        s.display();
    }
}
