package models;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * ElectricityBill class demonstrating Encapsulation
 * Represents an electricity bill with all necessary details
 */
public class ElectricityBill implements Serializable {
    private static final long serialVersionUID = 1L;

    // Private fields - Encapsulation
    private String billId;
    private String customerId;
    private String customerName;
    private String billingMonth; // Format: "YYYY-MM"
    private int previousReading;
    private int currentReading;
    private int unitsConsumed;
    private double amount;
    private LocalDate dueDate;
    private String paymentStatus; // "Paid" or "Unpaid"
    private LocalDate paymentDate;

    // Constructor
    public ElectricityBill(String billId, String customerId, String customerName,
            String billingMonth, int previousReading, int currentReading) {
        this.billId = billId;
        this.customerId = customerId;
        this.customerName = customerName;
        this.billingMonth = billingMonth;
        this.previousReading = previousReading;
        this.currentReading = currentReading;
        this.unitsConsumed = currentReading - previousReading;
        this.paymentStatus = "Unpaid";
        this.paymentDate = null;
        // Set due date to 15 days from bill generation
        this.dueDate = LocalDate.now().plusDays(15);
    }

    // Getters and Setters - Encapsulation
    public String getBillId() {
        return billId;
    }

    public void setBillId(String billId) {
        this.billId = billId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getBillingMonth() {
        return billingMonth;
    }

    public void setBillingMonth(String billingMonth) {
        this.billingMonth = billingMonth;
    }

    public int getPreviousReading() {
        return previousReading;
    }

    public void setPreviousReading(int previousReading) {
        this.previousReading = previousReading;
    }

    public int getCurrentReading() {
        return currentReading;
    }

    public void setCurrentReading(int currentReading) {
        this.currentReading = currentReading;
        this.unitsConsumed = currentReading - previousReading;
    }

    public int getUnitsConsumed() {
        return unitsConsumed;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    // Method to check if bill is overdue
    public boolean isOverdue() {
        return paymentStatus.equals("Unpaid") && LocalDate.now().isAfter(dueDate);
    }

    // Method to get formatted due date
    public String getFormattedDueDate() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
        return dueDate.format(formatter);
    }

    // Method to get formatted payment date
    public String getFormattedPaymentDate() {
        if (paymentDate == null) {
            return "N/A";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
        return paymentDate.format(formatter);
    }

    @Override
    public String toString() {
        return String.format("Bill ID: %s | Customer: %s | Month: %s | Amount: ₹%.2f | Status: %s",
                billId, customerName, billingMonth, amount, paymentStatus);
    }
}
