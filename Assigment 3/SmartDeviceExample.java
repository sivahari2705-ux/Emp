public class SmartDeviceExample {
    interface SmartDevice {
        void turnOn();
        void turnOff();
    }

    static class SmartTV implements SmartDevice {
        public void turnOn() { System.out.println("SmartTV turning on"); }
        public void turnOff() { System.out.println("SmartTV turning off"); }
    }

    static class SmartFan implements SmartDevice {
        public void turnOn() { System.out.println("SmartFan turning on"); }
        public void turnOff() { System.out.println("SmartFan turning off"); }
    }

    public static void main(String[] args) {
        SmartDevice tv = new SmartTV();
        SmartDevice fan = new SmartFan();
        tv.turnOn(); fan.turnOn();
        tv.turnOff(); fan.turnOff();
    }
}
