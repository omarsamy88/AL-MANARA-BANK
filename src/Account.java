public abstract class Account {
    private Customers owner;
    private  int accountNumber;
    protected double balance;
    private AccountStatus accountStatus;
    protected int successfulTransaction=0;
    private static int count=0;

    public Account(Customers owner, int accountNumber, double balance, AccountStatus accountStatus) {
        this.owner = owner;
        setBalance(balance);
        this.accountStatus = accountStatus;
        count++;
        this.accountNumber=count;
    }

    public abstract void withdraw(double amount);

    public void deposit(double amount) {
        if (amount > 0 && accountStatus.isTransaction()) {
            balance += amount;
            successfulTransaction++;
        }
    }

    public void setAccountStatus(AccountStatus accountStatus) {
        this.accountStatus = accountStatus;
    }


    public void numberofSuccessfulTransaction(){
        successfulTransaction++;
    }

    public void setBalance(double balance) {
        if(balance >= 0)
        this.balance = balance;
    }

    public Customers getOwner() {
        return owner;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public AccountStatus getAccountStatus() {
        return accountStatus;
    }

    public int getSuccessfulTransaction() {
        return successfulTransaction;
    }

    public static int getCount() {
        return count;
    }
}
