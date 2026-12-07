public class CheckingAccount extends Account {
    private double overdraftLimit;

    public CheckingAccount(String accountNumber, String ownerName, double initialBalance, double overdraftLimit) {
        super(accountNumber, ownerName, initialBalance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) throws InvalidTransactionException {
        if (amount <= 0) {
            throw new InvalidTransactionException("Withdrawal amount must be positive.");
        }
        if (amount > getBalance() + overdraftLimit) {
            throw new InvalidTransactionException(
                String.format("Exceeds overdraft limit of $%.2f.", overdraftLimit)
            );
        }
        setBalance(getBalance() - amount);
        System.out.printf("[%s] Withdrew $%.2f | New Balance: $%.2f%n",
                getAccountNumber(), amount, getBalance());
    }
}
