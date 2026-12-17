package lab6;

interface Notifier {
    void send(String number, float balance);
}

public class BankAccount {
    private final String number;
    private float balance;
    private Notifier notifier;

    public BankAccount(String number) {
        this(number, 0);
    }

    public BankAccount(String number, float balance) {
        if (balance < 0 || !Float.isFinite(balance))
            throw new IllegalArgumentException("Неверный баланс");
        this.number = number;
        this.balance = balance;
    }

    public void setNotifier(Notifier notifier) {
        this.notifier = notifier;
    }

    public float getBalance() {
        return balance;
    }

    public void deposit(float amount) {
        if (amount <= 0 || !Float.isFinite(balance + amount))
            throw new IllegalArgumentException("Неверная сумма");

        balance += amount;
        if (notifier != null)
            notifier.send(number, balance);
    }

    public void withdraw(float amount) {
        if (amount <= 0 || !Float.isFinite(amount))
            throw new IllegalArgumentException("Неверная сумма");
        if (amount > balance)
            throw new IllegalArgumentException("Insufficient funds");

        balance -= amount;
        if (notifier != null)
            notifier.send(number, balance);
    }
}
