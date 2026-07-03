public class SavingsAccount extends Account {

    private double rate;

    public SavingsAccount(String accountNo, double opening, double rate) {
        super(accountNo, opening);
        this.rate = rate;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        if (balance - amount < 0) {
            System.out.println("Withdrawal refused: would take Savings Account "
                    + accountNo + " below zero.");
            return false;
        }
        balance -= amount;
        return true;
    }

    public void addInterest() {
        balance += balance * (rate / 100.0);
    }
}
