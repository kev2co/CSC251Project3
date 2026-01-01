public class Policy {
    private static int policyCount = 0;

    private int policyNumber;
    private String providerName;
    private PolicyHolder holder;

    public Policy() {
        this.policyNumber = 0;
        this.providerName = "";
        this.holder = new PolicyHolder();
        policyCount++;
    }

    public Policy(int policyNumber, String providerName, PolicyHolder holder) {
        this.policyNumber = policyNumber;
        this.providerName = providerName;
        this.holder = new PolicyHolder(holder);
        policyCount++;
    }

    public static int getPolicyCount() {
        return policyCount;
    }

    public void setPolicyNumber(int policyNumber) {
        this.policyNumber = policyNumber;
    }

    public int getPolicyNumber() {
        return policyNumber;
    }

    public void setProviderName(String providerName) {
        this.providerName = providerName;
    }

    public String getProviderName() {
        return providerName;
    }

    public PolicyHolder getPolicyHolder() {
        return new PolicyHolder(holder);
    }

    public double calculatePrice() {
        double price = 600.0;
        
        if (holder.getAge() > 50) {
            price += 75.0;
        }
        
        if (holder.getSmokingStatus().equalsIgnoreCase("smoker")) {
            price += 100.0;
        }
        
        double bmi = holder.calculateBMI();
        
        if (bmi > 35) {
            price += (bmi - 35) * 20;
        }
        
        return price;
    }

    @Override
    public String toString() {
        return String.format("Policy Number: %d\n" +
                "Provider Name: %s\n" +
                "%s\n" +
                "Policy Price: $%.2f",
                policyNumber, providerName, holder.toString(), calculatePrice());
    }
}