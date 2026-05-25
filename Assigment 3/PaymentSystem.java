public class PaymentSystem {
    interface Payment {
        void pay(double amount);
    }

    static class CreditCardPayment implements Payment {
        public void pay(double amount) {
            System.out.println("Paid " + amount + " using Credit Card");
        }
    }

    static class UPIPayment implements Payment {
        public void pay(double amount) {
            System.out.println("Paid " + amount + " using UPI");
        }
    }

    public static void main(String[] args) {
        Payment p1 = new CreditCardPayment();
        Payment p2 = new UPIPayment();
        p1.pay(1500);
        p2.pay(250.75);
    }
}
