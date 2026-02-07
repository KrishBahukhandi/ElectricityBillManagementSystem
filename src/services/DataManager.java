package services;

import models.*;
import java.io.*;
import java.util.*;

/**
 * DataManager service class for data persistence
 * Handles saving and loading of customers and bills using serialization
 */
public class DataManager {
    private static final String DATA_DIR = "data";
    private static final String CUSTOMERS_FILE = DATA_DIR + "/customers.dat";
    private static final String BILLS_FILE = DATA_DIR + "/bills.dat";

    private List<Customer> customers;
    private List<ElectricityBill> bills;

    public DataManager() {
        customers = new ArrayList<>();
        bills = new ArrayList<>();

        // Create data directory if it doesn't exist
        File dataDir = new File(DATA_DIR);
        if (!dataDir.exists()) {
            dataDir.mkdirs();
        }

        // Load existing data
        loadCustomers();
        loadBills();
    }

    // Customer Management

    /**
     * Adds a new customer
     */
    public boolean addCustomer(Customer customer) {
        // Check if customer ID already exists
        if (findCustomerById(customer.getCustomerId()) != null) {
            return false;
        }
        customers.add(customer);
        saveCustomers();
        return true;
    }

    /**
     * Updates an existing customer
     */
    public boolean updateCustomer(Customer customer) {
        Customer existing = findCustomerById(customer.getCustomerId());
        if (existing == null) {
            return false;
        }
        customers.remove(existing);
        customers.add(customer);
        saveCustomers();
        return true;
    }

    /**
     * Deletes a customer
     */
    public boolean deleteCustomer(String customerId) {
        Customer customer = findCustomerById(customerId);
        if (customer == null) {
            return false;
        }
        customers.remove(customer);
        saveCustomers();
        return true;
    }

    /**
     * Finds a customer by ID
     */
    public Customer findCustomerById(String customerId) {
        for (Customer customer : customers) {
            if (customer.getCustomerId().equals(customerId)) {
                return customer;
            }
        }
        return null;
    }

    /**
     * Gets all customers
     */
    public List<Customer> getAllCustomers() {
        return new ArrayList<>(customers);
    }

    /**
     * Searches customers by name or ID
     */
    public List<Customer> searchCustomers(String query) {
        List<Customer> results = new ArrayList<>();
        String lowerQuery = query.toLowerCase();

        for (Customer customer : customers) {
            if (customer.getCustomerId().toLowerCase().contains(lowerQuery) ||
                    customer.getName().toLowerCase().contains(lowerQuery)) {
                results.add(customer);
            }
        }
        return results;
    }

    // Bill Management

    /**
     * Adds a new bill
     */
    public boolean addBill(ElectricityBill bill) {
        bills.add(bill);
        saveBills();
        return true;
    }

    /**
     * Updates an existing bill
     */
    public boolean updateBill(ElectricityBill bill) {
        ElectricityBill existing = findBillById(bill.getBillId());
        if (existing == null) {
            return false;
        }
        bills.remove(existing);
        bills.add(bill);
        saveBills();
        return true;
    }

    /**
     * Finds a bill by ID
     */
    public ElectricityBill findBillById(String billId) {
        for (ElectricityBill bill : bills) {
            if (bill.getBillId().equals(billId)) {
                return bill;
            }
        }
        return null;
    }

    /**
     * Gets all bills
     */
    public List<ElectricityBill> getAllBills() {
        return new ArrayList<>(bills);
    }

    /**
     * Gets bills for a specific customer
     */
    public List<ElectricityBill> getBillsByCustomerId(String customerId) {
        List<ElectricityBill> customerBills = new ArrayList<>();
        for (ElectricityBill bill : bills) {
            if (bill.getCustomerId().equals(customerId)) {
                customerBills.add(bill);
            }
        }
        return customerBills;
    }

    /**
     * Gets unpaid bills
     */
    public List<ElectricityBill> getUnpaidBills() {
        List<ElectricityBill> unpaidBills = new ArrayList<>();
        for (ElectricityBill bill : bills) {
            if (bill.getPaymentStatus().equals("Unpaid")) {
                unpaidBills.add(bill);
            }
        }
        return unpaidBills;
    }

    /**
     * Searches bills by various criteria
     */
    public List<ElectricityBill> searchBills(String query) {
        List<ElectricityBill> results = new ArrayList<>();
        String lowerQuery = query.toLowerCase();

        for (ElectricityBill bill : bills) {
            if (bill.getBillId().toLowerCase().contains(lowerQuery) ||
                    bill.getCustomerId().toLowerCase().contains(lowerQuery) ||
                    bill.getCustomerName().toLowerCase().contains(lowerQuery) ||
                    bill.getBillingMonth().toLowerCase().contains(lowerQuery)) {
                results.add(bill);
            }
        }
        return results;
    }

    // File Operations

    /**
     * Saves customers to file
     */
    private void saveCustomers() {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(CUSTOMERS_FILE))) {
            oos.writeObject(customers);
        } catch (IOException e) {
            System.err.println("Error saving customers: " + e.getMessage());
        }
    }

    /**
     * Loads customers from file
     */
    @SuppressWarnings("unchecked")
    private void loadCustomers() {
        File file = new File(CUSTOMERS_FILE);
        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(CUSTOMERS_FILE))) {
            customers = (List<Customer>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading customers: " + e.getMessage());
            customers = new ArrayList<>();
        }
    }

    /**
     * Saves bills to file
     */
    private void saveBills() {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(BILLS_FILE))) {
            oos.writeObject(bills);
        } catch (IOException e) {
            System.err.println("Error saving bills: " + e.getMessage());
        }
    }

    /**
     * Loads bills from file
     */
    @SuppressWarnings("unchecked")
    private void loadBills() {
        File file = new File(BILLS_FILE);
        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(BILLS_FILE))) {
            bills = (List<ElectricityBill>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading bills: " + e.getMessage());
            bills = new ArrayList<>();
        }
    }

    /**
     * Gets the total number of bills
     */
    public int getBillCount() {
        return bills.size();
    }

    /**
     * Gets the total number of customers
     */
    public int getCustomerCount() {
        return customers.size();
    }
}
