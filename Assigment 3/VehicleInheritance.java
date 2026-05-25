public class VehicleInheritance {
    static class Vehicle {
        void start() {
            System.out.println("Vehicle starting");
        }
    }

    static class Car extends Vehicle {
        @Override
        void start() {
            System.out.println("Car started with key");
        }
    }

    static class Bike extends Vehicle {
        @Override
        void start() {
            System.out.println("Bike started with kick/start button");
        }
    }

    public static void main(String[] args) {
        Vehicle v1 = new Car();
        Vehicle v2 = new Bike();
        v1.start();
        v2.start();
    }
}
