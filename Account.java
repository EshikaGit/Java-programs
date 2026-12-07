public abstract class Account {
    private String accountNumber;
    private String ownerName;
    private double balance;

    public Account(String accountNumber, String ownerName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = Math.max(0, initialBalance);
    }

    public String getAccountNumber() { return accountNumber; }
    public String getOwnerName() { return ownerName; }
    public double getBalance() { return balance; }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) throws InvalidTransactionException {
        if (amount <= 0) {
            throw new InvalidTransactionException("Deposit amount must be positive.");
        }
        balance += amount;
        System.out.printf("[%s] Deposited $%.2f | New Balance: $%.2f%n", accountNumber, amount, balance);
    }

    public abstract void withdraw(double amount) throws InvalidTransactionException;

    @Override
    public String toString() {
        return String.format("%s (%s) - Owner: %s | Balance: $%.2f",
                getClass().getSimpleName(), accountNumber, ownerName, balance);
    }
}
