public class Main {
    public static void main(String[] args) {

        SavingsAccount savings = new SavingsAccount("SAV-001", 100000, 5);
        CurrentAccount current = new CurrentAccount("CUR-001", 50000, 20000);

        Customer bathshebah = new Customer("Bathshebah Mirembe");
        bathshebah.addAccount(savings);
        bathshebah.addAccount(current);

        System.out.println(savings.generateStatement());
        System.out.println(current.generateStatement());

        System.out.println("\nTRANSACTIONS");
        savings.withdraw(150000); // refused: would go below zero
        savings.withdraw(30000); // allowed
        savings.addInterest(); // 5% interest on remaining balance

        current.withdraw(65000); // allowed, dips into overdraft
        current.withdraw(10000); // refused: exceeds overdraft limit

        System.out.println("\nAFTER TRANSACTIONS");
        System.out.println(savings.generateStatement());
        System.out.println(current.generateStatement());

        System.out.printf("%nTotal worth of %s: UGX %,.2f%n",
                bathshebah.getName(), bathshebah.totalWorth());
    }
}
