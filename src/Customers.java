public class Customers {
    private String fullName;
    private String nationalId;
    private String phoneNumber;
    private CustomerTiers customerTier;
    private  int customerId;
    private int accountCount=0;
    private static int count=0;

    public Customers(String nationalId,String fullName,String phoneNumber, CustomerTiers customerTier) {
        this.nationalId = nationalId;
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
        this.customerTier = customerTier;
        this.customerId=1001+count;
        count++;
    }

    public void increaseAccountCount() {
        accountCount++;
    }

    public void decreaseAccountCount() {
        if (accountCount > 0) {
            accountCount--;
        }
    }

    public int getAccountCount() {
        return accountCount;
    }

    public String getFullName() {
        return fullName;
    }

    public String getNationalId() {
        return nationalId;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public CustomerTiers getCutomerTier() {
        return customerTier;
    }

    public int getCustomerId() {
        return customerId;
    }

    public static int getCount() {
        return count;
    }


}
