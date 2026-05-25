public class ConstructorChaining {
    static class Person {
        String name;
        Person(String name) { this.name = name; }
    }

    static class Teacher extends Person {
        String subject;
        Teacher(String name, String subject) {
            super(name);
            this.subject = subject;
        }
        void display() { System.out.println("Teacher: " + name + ", Subject: " + subject); }
    }

    public static void main(String[] args) {
        Teacher t = new Teacher("Sonia", "Math");
        t.display();
    }
}
