public class Main {
    public static void main(String[] args) {
        Account[] accounts = new Account[2];
        accounts[0] = new SavingsAccount("SAV-101", "Jordan Lee", 1000.00, 0.045);
        accounts[1] = new CheckingAccount("CHK-202", "Alex Rivera", 500.00, 200.00);

        System.out.println("=== Initial Account States ===");
        for (Account acc : accounts) {
            System.out.println(acc);
        }

        System.out.println("\n=== Processing Polymorphic Transactions ===");
        for (Account acc : accounts) {
            try {
                acc.deposit(150.00);
acc.withdraw(700.00); // Savings: covered by balance. Checking: uses overdraft.
            } catch (InvalidTransactionException e) {
                System.out.printf("[%s] Transaction Failed: %s%n", acc.getAccountNumber(), e.getMessage());
            }

            // Downcast safely to call subclass-specific method
            if (acc instanceof SavingsAccount) {
                ((SavingsAccount) acc).applyMonthlyInterest();
            }
        }
System.out.println("\n=== Testing Invalid Transactions ===");
try {
    accounts[0].withdraw(5000.00);
} catch (InvalidTransactionException e) {
    System.out.println("Expected failure: " + e.getMessage());
}
try {
    accounts[1].deposit(-20.00);
} catch (InvalidTransactionException e) {
    System.out.println("Expected failure: " + e.getMessage());
}

        System.out.println("\n=== Final Account States ===");
        for (Account acc : accounts) {
            System.out.println(acc);
        }
    }
}
