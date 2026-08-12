public class FixedDepositAccount extends Account{
    private double interestRate;
    private int durationMonths;
    private int passedMonths;

    public FixedDepositAccount(Customers owner, int accountNumber, double balance, AccountStatus accountStatus, double interestRate, int durationMonths, int passedMonths) {
        super(owner, accountNumber, balance, accountStatus);
        this.interestRate = interestRate;
        this.durationMonths = durationMonths;
        this.passedMonths = passedMonths;
    }

    public void withdraw(double amount) {
        if(passedMonths>= durationMonths){
            if(amount<=balance && amount > 0){
                successfulTransaction++;
                balance-=amount;
            }
            else {
                System.out.println("Insufficient Balance.");
            }
        }
        else {
            System.out.println("Insufficient Months.");
        }
    }

    public void addMonth(){
        passedMonths++;
    }

    public int getDurationMonths() {
        return durationMonths;
    }

    public int getPassedMonths() {
        return passedMonths;
    }
}
