import java.util.*;
import java.text.DecimalFormat;

/**
 * Single-file console application for the interview task:
 * - PolicyHolder class
 * - calculateMaturityValue(investmentAmount, yearsInForce)
 * - findHighValuePolicies(listPolicyHolders) -> prints policies with investmentAmount > 100000
 *
 * Compile: javac PolicyApp.java
 * Run:     java PolicyApp
 */


public class PolicyApp {

    // PolicyHolder class as an inner static class (keeps single-file requirement)
    public static class PolicyHolder {
        private String policyId;
        private String name;
        private Double investmentAmount;
        private Integer yearsInForce;

        public PolicyHolder(String policyId, String name, Double investmentAmount, Integer yearsInForce) {
            this.policyId = policyId;
            this.name = name;
            this.investmentAmount = investmentAmount;
            this.yearsInForce = yearsInForce;
        }

        // Getters and setters
        public String getPolicyId() { return policyId; }
        public void setPolicyId(String policyId) { this.policyId = policyId; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public Double getInvestmentAmount() { return investmentAmount; }
        public void setInvestmentAmount(Double investmentAmount) { this.investmentAmount = investmentAmount; }

        public Integer getYearsInForce() { return yearsInForce; }
        public void setYearsInForce(Integer yearsInForce) { this.yearsInForce = yearsInForce; }

        @Override
        public String toString() {
            return "PolicyHolder{" +
                    "policyId='" + policyId + '\'' +
                    ", name='" + name + '\'' +
                    ", investmentAmount=" + investmentAmount +
                    ", yearsInForce=" + yearsInForce +
                    '}';
        }
    }

    /**
     * Calculate simple future value with fixed annual return of 8%
     * Formula: Future Value = Investment Amount * (1 + 0.08) ^ YearsInForce
     */
    public static double calculateMaturityValue(Double investmentAmount, Integer yearsInForce) {
        if (investmentAmount == null || yearsInForce == null) return 0.0;
        final double rate = 0.08; // 8% annual
        return investmentAmount * Math.pow(1.0 + rate, yearsInForce);
    }

    /**
     * Iterate through policies and print details of those where investmentAmount > 100,000
     */
    public static void findHighValuePolicies(List<PolicyHolder> listPolicyHolders) {
        if (listPolicyHolders == null || listPolicyHolders.isEmpty()) {
            System.out.println("No policies available.");
            return;
        }

        System.out.println("\nHigh value policies (investmentAmount > 100000):");
        boolean found = false;
        DecimalFormat df = new DecimalFormat("#,##0.00");
        for (PolicyHolder p : listPolicyHolders) {
            if (p.getInvestmentAmount() != null && p.getInvestmentAmount() > 100_000) {
                found = true;
                System.out.println("-------------------------------------------------");
                System.out.println("Policy ID      : " + p.getPolicyId());
                System.out.println("Name           : " + p.getName());
                System.out.println("Investment Amt : " + df.format(p.getInvestmentAmount()));
                System.out.println("Years In Force : " + p.getYearsInForce());
                double maturity = calculateMaturityValue(p.getInvestmentAmount(), p.getYearsInForce());
                System.out.println("Maturity Value : " + df.format(maturity));
            }
        }
        if (!found) {
            System.out.println("None found.");
        }
    }

    // Main method with sample data and demo
    public static void main(String[] args) {
        List<PolicyHolder> policies = new ArrayList<>();

        // Sample data
        policies.add(new PolicyHolder("P1001", "Amit Sharma", 50000.0, 3));
        policies.add(new PolicyHolder("P1002", "Sita Verma", 150000.0, 5));
        policies.add(new PolicyHolder("P1003", "Ravi Kumar", 250000.0, 10));
        policies.add(new PolicyHolder("P1004", "Neha Gupta", 90000.0, 2));
        policies.add(new PolicyHolder("P1005", "Anil Joshi", 100000.0, 4)); // exactly 100000 -> not greater

        DecimalFormat df = new DecimalFormat("#,##0.00");

        System.out.println("All policies and their maturity values (8% annual):");
        for (PolicyHolder p : policies) {
            double maturity = calculateMaturityValue(p.getInvestmentAmount(), p.getYearsInForce());
            System.out.printf("Policy ID: %s | Name: %s | Invest: %s | Years: %d | Maturity: %s%n",
                    p.getPolicyId(),
                    p.getName(),
                    df.format(p.getInvestmentAmount()),
                    p.getYearsInForce(),
                    df.format(maturity));
        }

        // Find and print high value policies (> 100,000)
        findHighValuePolicies(policies);

        // Example: how to add a new policy from console (optional)
        // Uncomment to enable reading from stdin

        ///* ---------------------If I have no need for scanner class then comment try and catch block---------------------
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("\nAdd a new policy? (y/n)");
            if ("y".equalsIgnoreCase(sc.nextLine().trim())) {
                System.out.print("Policy ID: "); String id = sc.nextLine();
                System.out.print("Name: "); String name = sc.nextLine();
                System.out.print("Investment Amount: "); double amt = Double.parseDouble(sc.nextLine());
                System.out.print("Years In Force: "); int yrs = Integer.parseInt(sc.nextLine());
                policies.add(new PolicyHolder(id, name, amt, yrs));
                System.out.println("Added. Re-running high value policies:");
                findHighValuePolicies(policies);
            }
        } catch (Exception ex) {
            System.err.println("Input error: " + ex.getMessage());
        }
        //*/ ---------------------If I have no need for scanner class then comment try and catch block---------------------
    }
}
