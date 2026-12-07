public class SavingsAccount extends Account {
    private double interestRate; // e.g., 0.04 for 4%

    public SavingsAccount(String accountNumber, String ownerName, double initialBalance, double interestRate) {
        super(accountNumber, ownerName, initialBalance);
        this.interestRate = interestRate;
    }

    public void applyMonthlyInterest() {
        double interest = getBalance() * (interestRate / 12.0);
        setBalance(getBalance() + interest);
        System.out.printf("[%s] Monthly interest added: $%.2f | New Balance: $%.2f%n",
                getAccountNumber(), interest, getBalance());
    }

    @Override
    public void withdraw(double amount) throws InvalidTransactionException {
        if (amount <= 0) {
            throw new InvalidTransactionException("Withdrawal amount must be positive.");
        }
        if (amount > getBalance()) {
            throw new InvalidTransactionException("Insufficient funds in SavingsAccount.");
        }
        setBalance(getBalance() - amount);
        System.out.printf("[%s] Withdrew $%.2f | New Balance: $%.2f%n",
                getAccountNumber(), amount, getBalance());
    }
}
