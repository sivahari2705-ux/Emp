import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class StudentDatabaseListMap {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Student> students = new ArrayList<>();
        Map<Integer, Student> studentMap = new HashMap<>();

        while (true) {
            System.out.println("\n1. Add student");
            System.out.println("2. Search student by ID");
            System.out.println("3. Display all students");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            int option = Integer.parseInt(scanner.nextLine().trim());

            if (option == 0) {
                break;
            }
            switch (option) {
                case 1 -> {
                    System.out.print("Enter student ID: ");
                    int id = Integer.parseInt(scanner.nextLine().trim());
                    System.out.print("Enter student name: ");
                    String name = scanner.nextLine().trim();
                    System.out.print("Enter student grade: ");
                    String grade = scanner.nextLine().trim();
                    Student student = new Student(id, name, grade);
                    students.add(student);
                    studentMap.put(id, student);
                    System.out.println("Student added.");
                }
                case 2 -> {
                    System.out.print("Enter student ID to search: ");
                    int id = Integer.parseInt(scanner.nextLine().trim());
                    if (studentMap.containsKey(id)) {
                        System.out.println(studentMap.get(id));
                    } else {
                        System.out.println("Student ID not found.");
                    }
                }
                case 3 -> {
                    System.out.println("All students:");
                    for (Student student : students) {
                        System.out.println(student);
                    }
                }
                default -> System.out.println("Invalid option.");
            }
        }
        scanner.close();
    }

    private static class Student {
        private final int id;
        private final String name;
        private final String grade;

        public Student(int id, String name, String grade) {
            this.id = id;
            this.name = name;
            this.grade = grade;
        }

        @Override
        public String toString() {
            return "ID: " + id + ", Name: " + name + ", Grade: " + grade;
        }
    }
}
