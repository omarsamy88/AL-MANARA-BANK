public class CurrentAccount extends Account {
    private final double overDraftLimit=1000;


    public CurrentAccount(Customers ownerName, int accountNumber, double balance, AccountStatus accountStatus) {
        super(ownerName, accountNumber, balance, accountStatus);
    }

    public void withdraw(double amount) {
        if(getAccountStatus() == AccountStatus.ACTIVE) {
            if (amount > 0) {
                double limit = balance - amount;

                if (limit >= -overDraftLimit) {
                    successfulTransaction++;
                    balance -= amount;
                } else {
                    System.out.println("Insufficient limit.");
                }
            } else {
                System.out.println("Insufficient amount.");
            }
        }
    }

    public double getOverDraftLimit() {
        return overDraftLimit;
    }

    public boolean isUsingOverdraft() {
        return balance < 0;
    }

}
