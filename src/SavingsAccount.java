public class SavingsAccount extends Account {
    private int successfulWithdraw=0;
    private double annualInterestRate;

    public SavingsAccount(Customers owner, int accountNumber, double balance, AccountStatus accountStatus, double annualInterestRate) {
        super(owner, accountNumber, balance, accountStatus);
        this.annualInterestRate = annualInterestRate;
    }

    public void withdraw(double amount){
        if(getAccountStatus() == AccountStatus.ACTIVE){
            if(amount<=balance && amount > 0){
                successfulWithdraw++;
                successfulTransaction++;
                balance-=amount;
            }
            else {
                System.out.println("Insufficient Balance.");
            }
        }
        else{
            System.out.println("Transaction rejected bec: "+ getAccountStatus());
        }

    }

    public int getSuccessfulWithdraw() {
        return successfulWithdraw;
    }

    public double getAnnualInterestRate() {
        return annualInterestRate;
    }
}
