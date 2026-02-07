package models;

/**
 * CommercialCustomer class demonstrating Inheritance and Polymorphism
 * Extends Customer class with commercial-specific billing logic
 */
public class CommercialCustomer extends Customer {
    private static final long serialVersionUID = 1L;

    // Commercial rate constants
    private static final double RATE_PER_UNIT = 15.0; // Flat rate per unit
    private static final double DEMAND_CHARGE = 500.0; // Fixed demand charge

    // Constructor
    public CommercialCustomer(String customerId, String name, String address,
            String phone, String email, String meterNumber) {
        super(customerId, name, address, phone, email, meterNumber, "Commercial");
    }

    /**
     * Polymorphic method - Calculates bill amount with flat rate + demand charge
     * Demonstrates Polymorphism
     */
    @Override
    public double calculateBillAmount(int unitsConsumed) {
        double consumptionCharge = unitsConsumed * RATE_PER_UNIT;
        return consumptionCharge + DEMAND_CHARGE;
    }

    // Method to get rate breakdown
    public String getRateBreakdown(int unitsConsumed) {
        double consumptionCharge = unitsConsumed * RATE_PER_UNIT;

        StringBuilder breakdown = new StringBuilder();
        breakdown.append("Commercial Rate Breakdown:\n");
        breakdown.append(String.format("Consumption: %d units × ₹%.2f = ₹%.2f\n",
                unitsConsumed, RATE_PER_UNIT, consumptionCharge));
        breakdown.append(String.format("Demand Charge: ₹%.2f\n", DEMAND_CHARGE));
        breakdown.append(String.format("Total: ₹%.2f\n", consumptionCharge + DEMAND_CHARGE));

        return breakdown.toString();
    }

    public double getDemandCharge() {
        return DEMAND_CHARGE;
    }

    public double getRatePerUnit() {
        return RATE_PER_UNIT;
    }
}
