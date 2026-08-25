package atm;

public class ATMService {

    // ---------- OVERLOADING: same name, different parameter lists ----------
    public void deposit(Account account, double amount) {
        account.deposit(amount);
        System.out.printf("Deposited PHP %.2fn", amount );
    }

    public void deposit(Account account, double amount, String note) {
        account.deposit(amount);
        System.out.printf("Deposited PHP %.2f with note [%s]. New balance: PHP %.2f%n", amount, note, account.getBalance());
    }

    // ---------- VARARGS: any number of amounts ----------
    public double depositAll(Account account, double... amounts) {
        double total = 0;
        for (double amount : amounts) {
            account.deposit(amount);
            total += amount;
        }
        return total;
    }

    // ---------- PASS-BY-VALUE: mutation vs. reassignment ----------
    public void tryToReplace(Account account) {
        account = new SavingsAccount("XX-000", "Ghost Account", 0, 0);
        System.out.println("Inside the method : " + account);
        /*
         * Explanation:
         * Java uses pass-by-value. When the object reference variable is passed into this method,
         * a copy of the reference value is handed over. Reassigning the local parameter 'account'
         * points the local variable to a brand-new object inside the method scope, but it has zero effect
         * on the caller's variable in main(), which still holds the original reference.
         */
    }

    public void addBonus(Account account, double bonus) {
        account.deposit(bonus);
        /*
         * Explanation:
         * Even though Java is pass-by-value, the copied reference points to the exact same object in memory.
         * Calling state-modifying methods (like deposit) on that object mutates its internal fields,
         * making the changes visible to any reference pointing to that object, including the variable in main().
         */
    }

    // ---------- TRANSFER ----------
    public void transfer(Account from, Account to, double amount)
            throws InsufficientFundsException {
        from.withdraw(amount);
        to.deposit(amount);
        System.out.printf("Successfully transferred PHP %.2f from %s to %s%n", amount, from.getAccountNumber(), to.getAccountNumber());
    }
}

