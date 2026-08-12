import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Customer[] customers = new Customer[20];
        Account[] accounts = new Account[50];
        int customerCount = 0;
        int choice;
        boolean flag = true;
        while (true) {
            System.out.println("1. Register New Customer");
            System.out.println("2. Open New Account");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Transfer Between Accounts");
            System.out.println("6. Display Customer Accounts");
            System.out.println("7. Display All Branch Accounts");
            System.out.println("8. Search Account by Number");
            System.out.println("9. Search Accounts by Type");
            System.out.println("10. Close an Account");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    if (customerCount >= customers.length) {
                        System.out.println("Customer storage is full.");
                        break;
                    }

                    System.out.println("Enter Your FullName: ");
                    String fullName=input.nextLine();
                    if(fullName.trim().isEmpty()){
                        System.out.println("name can't be empty");
                        String fullName=input.nextLine();
                    }

                    System.out.println("Enter NationalID: ");
                    String nationalId=input.nextLine();
                    boolean nationalIdExists = false;
                    for (int i = 0; i < customerCount; i++) {
                        if (customers[i].getNationalId().equals(nationalId)) {
                            nationalIdExists = true;
                            break;
                        }
                    }
                    if (nationalIdExists) {
                        System.out.println("NationalId already taken.");
                        break;
                    }

                    System.out.println("Enter PhoneNumber: ");
                    String phoneNumber=input.nextLine();
                    if (!phoneNumber.isEmpty()) {
                        if (!phoneNumber.matches("\\d{7,15}")) {
                            System.out.println( "Phone number must contain only digits and be between 7 and 15 digits." );
                            break;
                        }
                    }

                    System.out.println("Enter CustomerTier All in capital: ");
                    String customerTier=input.nextLine();
                    System.out.println("Select customer tier:");
                    System.out.println("1. STANDARD");
                    System.out.println("2. SILVER");
                    System.out.println("3. GOLD");
                    System.out.print("Enter choice: ");
                    int tierChoice = input.nextInt();
                    input.nextLine();
                    CustomerTiers customerTier;

                    switch (tierChoice){
                        case 1:
                            customerTier = CustomerTiers.STANDARD;
                            break;
                        case 2:
                            customerTier = CustomerTiers.SILVER;
                            break;
                        case 3:
                            customerTier = CustomerTiers.GOLD;
                            break;
                        default:
                            System.out.println("Invalid customer tier.");
                            break;
                    }

                    Customers customer = new Customers( nationalId, fullName, phoneNumber, customerTier );

                    customers[customerCount] = customer; customerCount++;

                    System.out.println("\nCustomer registered successfully.");
                    System.out.println("Customer ID: " + customer.getCustomerId());
                    System.out.println("Full Name: " + customer.getFullName());
                    System.out.println("National ID: " + customer.getNationalId());
                    System.out.println("Phone Number: " + customer.getPhoneNumber());
                    System.out.println("Customer Tier: " + customer.getCutomerTier());
                    break;
                case 2:
                    if (accountCount >= accounts.length) {
                        System.out.println("Account storage is full.");
                        break;
                    }

                    System.out.print("Enter customer ID: ");
                    int customerId = input.nextInt();
                    input.nextLine();
                    Customers owner = null;

                    for (int i = 0; i < customerCount; i++) {
                        if (customers[i].getCustomerId() == customerId) {
                            owner = customers[i];
                            break;
                        }
                    }

                    if (owner == null) {
                        System.out.println("Customer not found.");
                        break;
                    }

                    System.out.println("\nAccount Types:");
                    System.out.println("1. Savings Account");
                    System.out.println("2. Current Account");
                    System.out.println("3. Fixed Deposit Account");
                    System.out.print("Choose account type: ");
                    int accountType = input.nextInt();
                    input.nextLine();
                    System.out.print("Enter opening balance: ");
                    double openingBalance = input.nextDouble();
                    input.nextLine();

                    if (openingBalance < 0) {
                        System.out.println( "Opening balance cannot be negative." );
                        break;
                    }
                    Account account;
                    switch (accountType){
                        case 1:
                        double minimumBalance = 500;
                        if (openingBalance < minimumBalance) {
                            System.out.println( "Minimum Savings opening balance is " + minimumBalance );
                            break;
                        }
                        System.out.print( "Enter annual interest rate: " );
                        double annualInterestRate = input.nextDouble();
                        input.nextLine();
                        account = new SavingsAccount( owner, 0, openingBalance, AccountStatus.ACTIVE, annualInterestRate );

                        case 2:
                        double minimumBalance = 1000;
                        if (openingBalance < minimumBalance) {
                            System.out.println( "Minimum Current opening balance is " + minimumBalance );
                            break;
                        }
                        account = new CurrentAccount( owner, 0, openingBalance, AccountStatus.ACTIVE );

                        case 3:
                        double minimumBalance = 5000;
                        if (openingBalance < minimumBalance) {
                            System.out.println( "Minimum Fixed Deposit opening balance is " + minimumBalance );
                            break;
                        }
                        System.out.print( "Enter interest rate: " );
                        double interestRate = input.nextDouble();
                        System.out.print( "Enter duration in months: " );
                        int durationMonths = input.nextInt();
                        System.out.print( "Enter passed months: " );
                        int passedMonths = input.nextInt();
                        input.nextLine();
                        if (durationMonths <= 0) {
                            System.out.println( "Duration must be positive." );
                            break;
                        }
                        if (passedMonths < 0 || passedMonths > durationMonths) {
                            System.out.println( "Invalid passed months." );
                            break;
                        }
                        account = new FixedDepositAccount( owner, 0, openingBalance, AccountStatus.ACTIVE, interestRate, durationMonths, passedMonths );

                        default:
                            System.out.println( "Invalid account type." );
                            break;

                    }
                    accounts[accountCount] = account;
                    accountCount++;
                    owner.increaseAccountCount();
                    System.out.println( "\nAccount opened successfully." );
                    System.out.println( "Account Number: " + account.getAccountNumber() );
                    System.out.println( "Owner: " + owner.getFullName() );
                    System.out.println( "Balance: " + account.getBalance() );
                    break;
                case 3:
                    System.out.print( "Enter account number: " );
                    int depositAccountNumber = input.nextInt();
                    input.nextLine();
                    Account depositAccount = null;

                    for (int i = 0; i < accountCount; i++) {
                        if (accounts[i] .getAccountNumber() == depositAccountNumber) {
                            depositAccount = accounts[i];
                            break;
                        }
                    }

                    if (depositAccount == null) {
                        System.out.println( "Account not found." );
                        break;
                    }

                    if (!depositAccount .getAccountStatus() .isTransaction()) {
                        System.out.println( depositAccount .getAccountStatus() .getMessage() );
                        break;
                    }

                    System.out.print( "Enter deposit amount: " );
                    double depositAmount = input.nextDouble();
                    input.nextLine();

                    if (depositAmount <= 0) {
                        System.out.println( "Deposit amount must be positive." );
                        break;
                    }

                    depositAccount.setBalance( depositAccount.getBalance() + depositAmount );
                    depositAccount.numberofSuccessfulTransaction();
                    System.out.println( "Deposit successful." );
                    System.out.println( "New balance: " + depositAccount.getBalance() );
                break;
                case 4:
                    System.out.print( "Enter account number: " );
                    int withdrawAccountNumber = input.nextInt();
                    input.nextLine();
                    Account withdrawAccount = null;

                    for (int i = 0; i < accountCount; i++) {
                        if (accounts[i] .getAccountNumber() == withdrawAccountNumber) {
                            withdrawAccount = accounts[i];
                            break;
                        }
                    }

                    if (withdrawAccount == null) {
                        System.out.println( "Account not found." );
                        break;
                    }

                    if (!withdrawAccount .getAccountStatus() .isTransaction()) {
                        System.out.println( withdrawAccount .getAccountStatus() .getMessage() );
                        break;
                    }

                    System.out.print( "Enter withdrawal amount: " );
                    double withdrawAmount = input.nextDouble();
                    input.nextLine();
                    if (withdrawAmount <= 0) {
                        System.out.println( "Withdrawal amount must be positive." );
                        break;
                    }
                     withdrawAccount.withdraw( withdrawAmount );
                break;
                case 5:
                    System.out.print( "Enter source account number: " );
                    int sourceNumber = input.nextInt();
                    System.out.print( "Enter destination account number: " );
                    int destinationNumber = input.nextInt(); System.out.print( "Enter transfer amount: " );
                    double transferAmount = input.nextDouble();
                    input.nextLine();

                    if (sourceNumber == destinationNumber) {
                        System.out.println( "Source and destination accounts " + "must be different." );
                        break;
                    }

                    Account sourceAccount = null;
                    Account destinationAccount = null;

                    for (int i = 0; i < accountCount; i++) {
                        if (accounts[i] .getAccountNumber() == sourceNumber) {
                            sourceAccount = accounts[i];
                        }
                        if (accounts[i] .getAccountNumber() == destinationNumber) {
                            destinationAccount = accounts[i];
                        }
                    }

                    if (sourceAccount == null || destinationAccount == null) {
                        System.out.println( "One or both accounts were not found." );
                        break;
                    }

                    if (!sourceAccount .getAccountStatus() .isTransaction()) {
                        System.out.println( "Source account cannot transact." );
                        break;
                    }

                    if (!destinationAccount .getAccountStatus() .isTransaction()) {
                        System.out.println( "Destination account cannot receive money." );
                        break;
                    }

                    if (transferAmount <= 0) {
                        System.out.println( "Transfer amount must be positive." );
                        break;
                    }

                    double oldSourceBalance = sourceAccount.getBalance();
                    sourceAccount.withdraw( transferAmount );
                    double newSourceBalance = sourceAccount.getBalance();

                    if (newSourceBalance == oldSourceBalance) {
                        System.out.println( "Transfer failed." );
                        break;
                    }

                    double oldDestinationBalance = destinationAccount.getBalance();
                    destinationAccount.setBalance( oldDestinationBalance + transferAmount );
                    destinationAccount .numberofSuccessfulTransaction();
                    System.out.println( "Transfer successful." );
                    System.out.println( "Source balance: " + sourceAccount.getBalance() );
                    System.out.println( "Destination balance: " + destinationAccount.getBalance() );
                break;
                case 6:
                    System.out.print( "Enter customer ID: " );
                    int searchCustomerId = input.nextInt();
                    input.nextLine();
                    Customers searchedCustomer = null;

                    for (int i = 0; i < customerCount; i++) {
                        if (customers[i] .getCustomerId() == searchCustomerId) {
                            searchedCustomer = customers[i];
                            break;
                        }
                    }

                    if (searchedCustomer == null) {
                        System.out.println( "Customer not found." );
                        break;
                    }

                    System.out.println( "\nCustomer Information" );
                    System.out.println( "Customer ID: " + searchedCustomer.getCustomerId() );
                    System.out.println( "Name: " + searchedCustomer.getFullName() );
                    System.out.println( "National ID: " + searchedCustomer.getNationalId() );
                    System.out.println( "Phone: " + searchedCustomer.getPhoneNumber() );
                    System.out.println( "Tier: " + searchedCustomer.getCustomerTier() );
                    double combinedBalance = 0;
                    boolean hasAccounts = false;
                    System.out.println("\nAccounts:");

                    for (int i = 0; i < accountCount; i++) {
                        if (accounts[i] .getOwner() == searchedCustomer) {
                            hasAccounts = true;
                            Account current = accounts[i];
                            System.out.println( "\nAccount Number: " + current.getAccountNumber() );
                            if (current instanceof SavingsAccount) {
                                System.out.println( "Account Type: Savings" );
                            }
                            else if (current instanceof CurrentAccount) {
                                System.out.println( "Account Type: Current" );
                            }
                            else if (current instanceof FixedDepositAccount) {
                                System.out.println( "Account Type: Fixed Deposit" );
                            }
                            System.out.println( "Balance: " + current.getBalance() );
                            System.out.println( "Status: " + current.getAccountStatus() );
                            System.out.println( "Transactions: " + current .getSuccessfulTransaction() );
                            combinedBalance += current.getBalance();
                        }
                    }

                    if (!hasAccounts) {
                        System.out.println( "This customer has no accounts." );
                    }

                    System.out.println( "\nCombined Balance: " + combinedBalance );
                break;
                case 7:
                    if (accountCount == 0) {
                        System.out.println( "No accounts available." );
                        break;
                    }

                    for (int i = 0; i < accountCount; i++) {
                        Account current = accounts[i];
                        System.out.println( "Account Number: " + current.getAccountNumber() );
                        System.out.println( "Owner: " + current .getOwner() .getFullName() );

                        if (current instanceof SavingsAccount) {
                            System.out.println( "Type: Savings" );
                        }

                        else if (current instanceof CurrentAccount) {
                            System.out.println( "Type: Current" );
                        }

                        else if (current instanceof FixedDepositAccount) {
                            System.out.println( "Type: Fixed Deposit" );
                        }
                        System.out.println( "Balance: " + current.getBalance() );
                        System.out.println( "Status: " + current.getAccountStatus() );
                        System.out.println( "Transactions: " + current .getSuccessfulTransaction() ); }
                    break;
                case 8:
                    System.out.print( "Enter account number: " );
                    int searchAccountNumber = input.nextInt();
                    input.nextLine();
                    Account searchedAccount = null;

                    for (int i = 0; i < accountCount; i++) {
                        if (accounts[i] .getAccountNumber() == searchAccountNumber) {
                            searchedAccount = accounts[i];
                            break;
                        }
                    }
                    if (searchedAccount == null) {
                        System.out.println( "Account not found." );
                        break;
                    }
                    System.out.println( "\nAccount Number: " + searchedAccount .getAccountNumber() );
                    System.out.println( "Owner: " + searchedAccount .getOwner() .getFullName() );
                    if (searchedAccount instanceof SavingsAccount) {
                        SavingsAccount savings = (SavingsAccount) searchedAccount;
                        System.out.println( "Type: Savings" );
                        System.out.println( "Annual Interest Rate: " + savings .getAnnualInterestRate() );
                        System.out.println( "Successful Withdrawals: " + savings .getSuccessfulWithdraw() );
                    }
                    else if (searchedAccount instanceof CurrentAccount) {
                        CurrentAccount current = (CurrentAccount) searchedAccount;
                        System.out.println( "Type: Current" );
                        System.out.println( "Overdraft Limit: " + current .getOverDraftLimit() );
                        System.out.println( "Using Overdraft: " + current .isUsingOverdraft() );
                    }
                    else if (searchedAccount instanceof FixedDepositAccount) {
                        FixedDepositAccount fixed = (FixedDepositAccount) searchedAccount;
                        System.out.println( "Type: Fixed Deposit" );
                        System.out.println( "Interest Rate: " + fixed .getInterestRate() );
                        System.out.println( "Duration: " + fixed .getDurationMonths() + " months" );
                        System.out.println( "Passed Months: " + fixed .getPassedMonths() );
                        System.out.println( "Matured: " + fixed .isMatured() );
                    }
                    System.out.println( "Balance: " + searchedAccount.getBalance() );
                    System.out.println( "Status: " + searchedAccount .getAccountStatus() );
                    System.out.println( "Successful Transactions: " + searchedAccount .getSuccessfulTransaction() );
                break;
                case 9:
                    System.out.println("1. Savings");
                    System.out.println("2. Current");
                    System.out.println("3. Fixed Deposit");
                    System.out.print( "Choose account type: " );
                    int searchType = input.nextInt();
                    input.nextLine();
                    int matchingAccounts = 0;
                    double totalBalance = 0;
                    for (int i = 0; i < accountCount; i++) {
                        Account current = accounts[i];
                        boolean match = false;
                        if (searchType == 1 && current instanceof SavingsAccount) {
                            match = true;
                        }
                        else if (searchType == 2 && current instanceof CurrentAccount) {
                            match = true;
                        }
                        else if (searchType == 3 && current instanceof FixedDepositAccount) {
                            match = true;
                        }
                        if (match) { matchingAccounts++;
                            System.out.println( "Account Number: " + current .getAccountNumber() );
                            System.out.println( "Owner: " + current .getOwner() .getFullName() );
                            System.out.println( "Balance: " + current .getBalance() );
                            System.out.println( "Status: " + current .getAccountStatus() );
                            System.out.println( "Transactions: " + current .getSuccessfulTransaction() );
                            totalBalance += current.getBalance();
                        }
                    }
                    if (matchingAccounts == 0) {
                        System.out.println( "No matching accounts found." );
                    }
                    System.out.println( "\nNumber of matching accounts: " + matchingAccounts );
                    System.out.println( "Combined Balance: " + totalBalance );
                break;
                case 10:
                    System.out.print( "Enter account number: " );
                    int closeAccountNumber = input.nextInt();
                    input.nextLine();
                    Account closeAccount = null;
                    for (int i = 0; i < accountCount; i++) {
                        if (accounts[i] .getAccountNumber() == closeAccountNumber) {
                            closeAccount = accounts[i];
                            break;
                        }
                    }
                    if (closeAccount == null) {
                        System.out.println( "Account not found." );
                        break;
                    }
                    if (closeAccount .getAccountStatus() == AccountStatus.CLOSED) {
                        System.out.println( "Account is already closed." );
                        break;
                    }
                    if (closeAccount.getBalance() != 0) {
                        System.out.println( "Account cannot be closed." );
                        System.out.println( "Balance must be exactly 0." );
                        break;
                    }
                    if (closeAccount instanceof FixedDepositAccount) {
                        FixedDepositAccount fixed = (FixedDepositAccount) closeAccount;
                        if (!fixed.isMatured()) {
                            System.out.println( "Fixed Deposit has not matured yet." );
                            System.out.println( "Remaining months: " + ( fixed.getDurationMonths() - fixed.getPassedMonths() ) );
                            break;
                        }
                    }
                    closeAccount.setAccountStatus( AccountStatus.CLOSED );
                    closeAccount .getOwner() .decreaseAccountCount();
                    System.out.println( "Account closed successfully." );
                break;
                case 0:
                    System.out.println("<>Good Bye<>");
                    flag = false;
                break;
                default:
                    System.out.println( "Invalid menu choice." );
            }
        }
    }
}