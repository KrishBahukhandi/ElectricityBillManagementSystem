package utils;

import models.*;
import services.*;
import java.time.LocalDate;

/**
 * Utility class to generate sample data for testing and demonstration
 */
public class SampleDataGenerator {

    public static void generateSampleData(DataManager dataManager) {
        System.out.println("Generating sample data...");

        // Check if data already exists
        if (dataManager.getCustomerCount() > 0) {
            System.out.println("Data already exists. Skipping sample data generation.");
            return;
        }

        // Generate Sample Customers
        generateSampleCustomers(dataManager);

        // Generate Sample Bills
        generateSampleBills(dataManager);

        System.out.println("Sample data generated successfully!");
        System.out.println("Total Customers: " + dataManager.getCustomerCount());
        System.out.println("Total Bills: " + dataManager.getBillCount());
    }

    private static void generateSampleCustomers(DataManager dataManager) {
        // Residential Customers
        Customer c1 = new ResidentialCustomer(
                "C001", "Rajesh Kumar", "123 MG Road, Bangalore",
                "9876543210", "rajesh@email.com", "MTR001");
        dataManager.addCustomer(c1);

        Customer c2 = new ResidentialCustomer(
                "C002", "Priya Sharma", "456 Indira Nagar, Bangalore",
                "9876543211", "priya@email.com", "MTR002");
        dataManager.addCustomer(c2);

        Customer c3 = new ResidentialCustomer(
                "C003", "Amit Patel", "789 Koramangala, Bangalore",
                "9876543212", "amit@email.com", "MTR003");
        dataManager.addCustomer(c3);

        Customer c4 = new ResidentialCustomer(
                "C004", "Sanya Verma", "321 Whitefield, Bangalore",
                "9876543213", "sanya@email.com", "MTR004");
        dataManager.addCustomer(c4);

        Customer c5 = new ResidentialCustomer(
                "C005", "Vikram Singh", "654 HSR Layout, Bangalore",
                "9876543214", "vikram@email.com", "MTR005");
        dataManager.addCustomer(c5);

        // Commercial Customers
        Customer c6 = new CommercialCustomer(
                "C006", "Tech Solutions Pvt Ltd", "100 Electronic City, Bangalore",
                "9876543215", "contact@techsol.com", "MTR006");
        dataManager.addCustomer(c6);

        Customer c7 = new CommercialCustomer(
                "C007", "Green Cafe & Restaurant", "200 Church Street, Bangalore",
                "9876543216", "info@greencafe.com", "MTR007");
        dataManager.addCustomer(c7);

        Customer c8 = new CommercialCustomer(
                "C008", "Smart Retail Store", "300 Commercial Street, Bangalore",
                "9876543217", "admin@smartretail.com", "MTR008");
        dataManager.addCustomer(c8);

        System.out.println("Generated 8 sample customers (5 Residential, 3 Commercial)");
    }

    private static void generateSampleBills(DataManager dataManager) {
        BillCalculator billCalculator = new BillCalculator();

        // Get all customers
        java.util.List<Customer> customers = dataManager.getAllCustomers();

        // Generate bills for the past 3 months
        String[] months = { "2025-11", "2025-12", "2026-01" };
        int billCounter = 1;

        for (String month : months) {
            for (Customer customer : customers) {
                // Generate random meter readings
                int previousReading = 1000 + (billCounter * 100);
                int currentReading;

                if (customer instanceof ResidentialCustomer) {
                    // Residential: 150-350 units
                    currentReading = previousReading + 150 + (int) (Math.random() * 200);
                } else {
                    // Commercial: 800-1200 units
                    currentReading = previousReading + 800 + (int) (Math.random() * 400);
                }

                String billId = BillCalculator.generateBillId(billCounter - 1);
                ElectricityBill bill = billCalculator.generateBill(
                        customer, billId, month, previousReading, currentReading);

                // Mark some bills as paid (70% paid, 30% unpaid)
                if (Math.random() < 0.7) {
                    bill.setPaymentStatus("Paid");
                    // Set payment date a few days after bill generation
                    bill.setPaymentDate(LocalDate.now().minusDays((int) (Math.random() * 30)));
                }

                dataManager.addBill(bill);
                billCounter++;
            }
        }

        System.out.println("Generated " + (billCounter - 1) + " sample bills across 3 months");
    }
}
