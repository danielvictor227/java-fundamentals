package practice.Account;

public class Account {
    private double balance;

    Account(double balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("You can't create an Account with a negative balance");
        }
        this.balance = balance;
    }

    public void deposit(double value) {
        if (value <= 0) {
            throw new IllegalArgumentException("The value to deposit needs to be greater than 0");
        }
        balance += value;
    }

    public void withdraw(double value) {
        if (value <= 0) {
            throw new IllegalArgumentException("The value to withdraw should be greater than 0");
        }
        if (balance - value < 0) {
            throw new SaldoInsuficienteException("Insuffient funds.");
        }

        balance -= value;
    }

    public double getBalance() {
        return this.balance;
    }
}
