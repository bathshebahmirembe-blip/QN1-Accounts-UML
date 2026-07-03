public class CurrentAccount extends Account {

    private double overdraft;

    public CurrentAccount(String accountNo, double opening, double overdraft) {
        super(accountNo, opening);
        this.overdraft = overdraft;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        if (balance - amount < -overdraft) {
            System.out.println("Withdrawal refused: would exceed overdraft limit on Current Account "
                    + accountNo + ".");
            return false;
        }
        balance -= amount;
        return true;
    }
}
