public class AnimalSystem {
    static abstract class Animal {
        abstract void makeSound();
    }

    interface Pet {
        void play();
    }

    static class Dog extends Animal implements Pet {
        void makeSound() { System.out.println("Dog: Woof"); }
        public void play() { System.out.println("Dog plays fetch"); }
    }

    static class Cat extends Animal implements Pet {
        void makeSound() { System.out.println("Cat: Meow"); }
        public void play() { System.out.println("Cat plays with yarn"); }
    }

    public static void main(String[] args) {
        Animal a1 = new Dog();
        Animal a2 = new Cat();
        a1.makeSound(); a2.makeSound();
        Pet p1 = (Pet) a1; p1.play();
        Pet p2 = (Pet) a2; p2.play();
    }
}
