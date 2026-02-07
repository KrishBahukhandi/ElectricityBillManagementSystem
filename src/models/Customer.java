package models;

import java.io.Serializable;

/**
 * Abstract Customer class demonstrating Abstraction and Encapsulation
 * Base class for all customer types
 */
public abstract class Customer implements Serializable {
    private static final long serialVersionUID = 1L;
    
    // Private fields - Encapsulation
    private String customerId;
    private String name;
    private String address;
    private String phone;
    private String email;
    private String meterNumber;
    private String customerType; // "Residential" or "Commercial"
    
    // Constructor
    public Customer(String customerId, String name, String address, String phone, 
                   String email, String meterNumber, String customerType) {
        this.customerId = customerId;
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.email = email;
        this.meterNumber = meterNumber;
        this.customerType = customerType;
    }
    
    // Abstract method - Abstraction (different implementation for each customer type)
    public abstract double calculateBillAmount(int unitsConsumed);
    
    // Getters and Setters - Encapsulation
    public String getCustomerId() {
        return customerId;
    }
    
    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getMeterNumber() {
        return meterNumber;
    }
    
    public void setMeterNumber(String meterNumber) {
        this.meterNumber = meterNumber;
    }
    
    public String getCustomerType() {
        return customerType;
    }
    
    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }
    
    @Override
    public String toString() {
        return "Customer ID: " + customerId + ", Name: " + name + ", Type: " + customerType;
    }
}
