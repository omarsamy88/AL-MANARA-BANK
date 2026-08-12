public enum CustomerTiers {
    STANDARD(50,0),
    SILVER(25,0.01),
    GOLD(0,0.05);
    private final double monthlyFee;
    private final double interestBonus;

    CustomerTiers(double monthlyFee, double interestBonus) {
        this.monthlyFee = monthlyFee;
        this.interestBonus = interestBonus;
    }

    public double getMonthlyFee() {
        return monthlyFee;
    }

    public double getInterestBonus() {
        return interestBonus;
    }
}
