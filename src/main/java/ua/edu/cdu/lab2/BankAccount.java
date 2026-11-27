package ua.edu.cdu.lab2;

/**
 * Банківський рахунок (варіант 1): поповнення та зняття коштів.
 */
public class BankAccount {

    private final String owner;
    private double balance;

    public BankAccount(String owner) {
        this(owner, 0.0);
    }

    public BankAccount(String owner, double initialBalance) {
        if (owner == null || owner.isBlank()) {
            throw new IllegalArgumentException("Власник рахунку не може бути порожнім");
        }
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Початковий баланс не може бути від'ємним: " + initialBalance);
        }
        this.owner = owner;
        this.balance = initialBalance;
    }

    /** Поповнення рахунку. Сума має бути додатною. */
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сума поповнення має бути додатною: " + amount);
        }
        balance += amount;
    }

    /** Зняття коштів. Сума має бути додатною і не більшою за баланс. */
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сума зняття має бути додатною: " + amount);
        }
        if (amount > balance) {
            throw new InsufficientFundsException(amount, balance);
        }
        balance -= amount;
    }

    public double getBalance() {
        return balance;
    }

    public String getOwner() {
        return owner;
    }
}
