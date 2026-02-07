package models;

/**
 * ResidentialCustomer class demonstrating Inheritance and Polymorphism
 * Extends Customer class with residential-specific billing logic
 */
public class ResidentialCustomer extends Customer {
    private static final long serialVersionUID = 1L;

    // Residential rate constants (Tiered pricing)
    private static final double RATE_TIER1 = 5.0; // 0-100 units
    private static final double RATE_TIER2 = 7.0; // 101-200 units
    private static final double RATE_TIER3 = 10.0; // 201-500 units
    private static final double RATE_TIER4 = 12.0; // Above 500 units

    // Constructor
    public ResidentialCustomer(String customerId, String name, String address,
            String phone, String email, String meterNumber) {
        super(customerId, name, address, phone, email, meterNumber, "Residential");
    }

    /**
     * Polymorphic method - Calculates bill amount using tiered pricing
     * Demonstrates Polymorphism
     */
    @Override
    public double calculateBillAmount(int unitsConsumed) {
        double amount = 0.0;

        if (unitsConsumed <= 100) {
            // Tier 1: 0-100 units
            amount = unitsConsumed * RATE_TIER1;
        } else if (unitsConsumed <= 200) {
            // Tier 2: 101-200 units
            amount = (100 * RATE_TIER1) + ((unitsConsumed - 100) * RATE_TIER2);
        } else if (unitsConsumed <= 500) {
            // Tier 3: 201-500 units
            amount = (100 * RATE_TIER1) + (100 * RATE_TIER2) +
                    ((unitsConsumed - 200) * RATE_TIER3);
        } else {
            // Tier 4: Above 500 units
            amount = (100 * RATE_TIER1) + (100 * RATE_TIER2) +
                    (300 * RATE_TIER3) + ((unitsConsumed - 500) * RATE_TIER4);
        }

        return amount;
    }

    // Method to get rate breakdown
    public String getRateBreakdown(int unitsConsumed) {
        StringBuilder breakdown = new StringBuilder();
        breakdown.append("Residential Rate Breakdown:\n");

        if (unitsConsumed <= 100) {
            breakdown.append(String.format("%d units × ₹%.2f = ₹%.2f\n",
                    unitsConsumed, RATE_TIER1, unitsConsumed * RATE_TIER1));
        } else if (unitsConsumed <= 200) {
            breakdown.append(String.format("100 units × ₹%.2f = ₹%.2f\n", RATE_TIER1, 100 * RATE_TIER1));
            breakdown.append(String.format("%d units × ₹%.2f = ₹%.2f\n",
                    (unitsConsumed - 100), RATE_TIER2, (unitsConsumed - 100) * RATE_TIER2));
        } else if (unitsConsumed <= 500) {
            breakdown.append(String.format("100 units × ₹%.2f = ₹%.2f\n", RATE_TIER1, 100 * RATE_TIER1));
            breakdown.append(String.format("100 units × ₹%.2f = ₹%.2f\n", RATE_TIER2, 100 * RATE_TIER2));
            breakdown.append(String.format("%d units × ₹%.2f = ₹%.2f\n",
                    (unitsConsumed - 200), RATE_TIER3, (unitsConsumed - 200) * RATE_TIER3));
        } else {
            breakdown.append(String.format("100 units × ₹%.2f = ₹%.2f\n", RATE_TIER1, 100 * RATE_TIER1));
            breakdown.append(String.format("100 units × ₹%.2f = ₹%.2f\n", RATE_TIER2, 100 * RATE_TIER2));
            breakdown.append(String.format("300 units × ₹%.2f = ₹%.2f\n", RATE_TIER3, 300 * RATE_TIER3));
            breakdown.append(String.format("%d units × ₹%.2f = ₹%.2f\n",
                    (unitsConsumed - 500), RATE_TIER4, (unitsConsumed - 500) * RATE_TIER4));
        }

        return breakdown.toString();
    }
}
