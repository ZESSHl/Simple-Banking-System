public class Account {
    private double balance;

    public Account() {
        this.balance = 1000;
    }

    public Account(double balance) {
        if (balance > 1000) {
            this.balance = balance;
        } else {
            this.balance = 1000.0;
        }
    }

    public double getBalance() {
        return balance;
    }

    public boolean deposit(double amount) {
        if (amount > 0.0) {
            balance += amount;
            return true;
        }
        return false;
    }

    public boolean withdraw(double amount) {
        if (amount > 0.0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public boolean transferTo(Account other, double amount) {
        if (other == null) return false;
        if (amount <= 0.0) return false;

        if (this.withdraw(amount)) {
            other.deposit(amount);
            return true;
        }
        return false;
    }
}