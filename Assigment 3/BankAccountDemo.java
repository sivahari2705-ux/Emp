public class BankAccountDemo {
    static abstract class BankAccount {
        double balance = 0;
        void deposit(double amt) { balance += amt; }
        abstract void withdraw(double amt);
    }

    static class SavingsAccount extends BankAccount {
        @Override
        void withdraw(double amt) {
            if (amt <= balance) balance -= amt;
            else System.out.println("Insufficient balance");
        }
    }

    static class CurrentAccount extends BankAccount {
        double overdraftLimit = 1000;
        @Override
        void withdraw(double amt) {
            if (amt <= balance + overdraftLimit) balance -= amt;
            else System.out.println("Exceeds overdraft limit");
        }
    }

    public static void main(String[] args) {
        SavingsAccount s = new SavingsAccount();
        CurrentAccount c = new CurrentAccount();
        s.deposit(2000); s.withdraw(500); System.out.println("Savings balance: " + s.balance);
        c.deposit(500); c.withdraw(1200); System.out.println("Current balance: " + c.balance);
    }
}
