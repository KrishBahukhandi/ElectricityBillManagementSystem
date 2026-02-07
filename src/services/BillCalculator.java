package services;

import models.*;
import java.time.LocalDate;

/**
 * BillCalculator service class demonstrating Polymorphism
 * Handles bill generation using polymorphic customer objects
 */
public class BillCalculator {

    /**
     * Generates a bill for any customer type
     * Demonstrates Polymorphism - works with any Customer subclass
     */
    public ElectricityBill generateBill(Customer customer, String billId,
            String billingMonth, int previousReading,
            int currentReading) {
        // Create bill object
        ElectricityBill bill = new ElectricityBill(
                billId,
                customer.getCustomerId(),
                customer.getName(),
                billingMonth,
                previousReading,
                currentReading);

        // Calculate amount using polymorphic method
        // This will call the appropriate calculateBillAmount() based on customer type
        double amount = customer.calculateBillAmount(bill.getUnitsConsumed());
        bill.setAmount(amount);

        return bill;
    }

    /**
     * Validates meter readings
     */
    public boolean validateReadings(int previousReading, int currentReading) {
        if (previousReading < 0 || currentReading < 0) {
            return false;
        }
        if (currentReading < previousReading) {
            return false;
        }
        return true;
    }

    /**
     * Calculates late fee if bill is overdue
     */
    public double calculateLateFee(ElectricityBill bill) {
        if (bill.isOverdue()) {
            // 5% late fee
            return bill.getAmount() * 0.05;
        }
        return 0.0;
    }

    /**
     * Gets the next bill ID
     */
    public static String generateBillId(int count) {
        return String.format("BILL%05d", count + 1);
    }

    /**
     * Gets detailed bill breakdown
     */
    public String getBillBreakdown(Customer customer, int unitsConsumed) {
        if (customer instanceof ResidentialCustomer) {
            return ((ResidentialCustomer) customer).getRateBreakdown(unitsConsumed);
        } else if (customer instanceof CommercialCustomer) {
            return ((CommercialCustomer) customer).getRateBreakdown(unitsConsumed);
        }
        return "Unable to generate breakdown";
    }
}
