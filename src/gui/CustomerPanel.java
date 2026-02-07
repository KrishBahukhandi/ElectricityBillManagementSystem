package gui;

import models.*;
import services.DataManager;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;

/**
 * Customer management panel
 */
public class CustomerPanel extends JPanel {
    private DataManager dataManager;
    private JTextField txtCustomerId, txtName, txtAddress, txtPhone, txtEmail, txtMeterNumber;
    private JComboBox<String> cmbCustomerType;
    private JTable customerTable;
    private DefaultTableModel tableModel;
    private JButton btnAdd, btnUpdate, btnDelete, btnClear;

    public CustomerPanel(DataManager dataManager) {
        this.dataManager = dataManager;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Create components
        createFormPanel();
        createTablePanel();

        // Load initial data
        refreshTable();
    }

    /**
     * Creates the form panel for customer input
     */
    private void createFormPanel() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                "Customer Details",
                0,
                0,
                new Font("Arial", Font.BOLD, 14)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Customer ID
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Customer ID:"), gbc);
        gbc.gridx = 1;
        txtCustomerId = new JTextField(20);
        formPanel.add(txtCustomerId, gbc);

        // Name
        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        txtName = new JTextField(20);
        formPanel.add(txtName, gbc);

        // Customer Type
        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Customer Type:"), gbc);
        gbc.gridx = 1;
        cmbCustomerType = new JComboBox<>(new String[] { "Residential", "Commercial" });
        formPanel.add(cmbCustomerType, gbc);

        // Address
        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(new JLabel("Address:"), gbc);
        gbc.gridx = 1;
        txtAddress = new JTextField(20);
        formPanel.add(txtAddress, gbc);

        // Phone
        gbc.gridx = 0;
        gbc.gridy = 4;
        formPanel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1;
        txtPhone = new JTextField(20);
        formPanel.add(txtPhone, gbc);

        // Email
        gbc.gridx = 0;
        gbc.gridy = 5;
        formPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        txtEmail = new JTextField(20);
        formPanel.add(txtEmail, gbc);

        // Meter Number
        gbc.gridx = 0;
        gbc.gridy = 6;
        formPanel.add(new JLabel("Meter Number:"), gbc);
        gbc.gridx = 1;
        txtMeterNumber = new JTextField(20);
        formPanel.add(txtMeterNumber, gbc);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnAdd = new JButton("Add Customer");
        btnUpdate = new JButton("Update Customer");
        btnDelete = new JButton("Delete Customer");
        btnClear = new JButton("Clear");

        btnAdd.addActionListener(e -> addCustomer());
        btnUpdate.addActionListener(e -> updateCustomer());
        btnDelete.addActionListener(e -> deleteCustomer());
        btnClear.addActionListener(e -> clearForm());

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);

        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);

        add(formPanel, BorderLayout.NORTH);
    }

    /**
     * Creates the table panel to display customers
     */
    private void createTablePanel() {
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                "Customer List",
                0,
                0,
                new Font("Arial", Font.BOLD, 14)));

        // Create table
        String[] columns = { "Customer ID", "Name", "Type", "Phone", "Email", "Meter Number" };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        customerTable = new JTable(tableModel);
        customerTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        customerTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedCustomer();
            }
        });

        JScrollPane scrollPane = new JScrollPane(customerTable);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        add(tablePanel, BorderLayout.CENTER);
    }

    /**
     * Adds a new customer
     */
    private void addCustomer() {
        if (!validateInput()) {
            return;
        }

        String customerId = txtCustomerId.getText().trim();
        String name = txtName.getText().trim();
        String type = (String) cmbCustomerType.getSelectedItem();
        String address = txtAddress.getText().trim();
        String phone = txtPhone.getText().trim();
        String email = txtEmail.getText().trim();
        String meterNumber = txtMeterNumber.getText().trim();

        Customer customer;
        if (type.equals("Residential")) {
            customer = new ResidentialCustomer(customerId, name, address, phone, email, meterNumber);
        } else {
            customer = new CommercialCustomer(customerId, name, address, phone, email, meterNumber);
        }

        if (dataManager.addCustomer(customer)) {
            JOptionPane.showMessageDialog(this, "Customer added successfully!", "Success",
                    JOptionPane.INFORMATION_MESSAGE);
            clearForm();
            refreshTable();
        } else {
            JOptionPane.showMessageDialog(this, "Customer ID already exists!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Updates an existing customer
     */
    private void updateCustomer() {
        if (!validateInput()) {
            return;
        }

        String customerId = txtCustomerId.getText().trim();
        String name = txtName.getText().trim();
        String type = (String) cmbCustomerType.getSelectedItem();
        String address = txtAddress.getText().trim();
        String phone = txtPhone.getText().trim();
        String email = txtEmail.getText().trim();
        String meterNumber = txtMeterNumber.getText().trim();

        Customer customer;
        if (type.equals("Residential")) {
            customer = new ResidentialCustomer(customerId, name, address, phone, email, meterNumber);
        } else {
            customer = new CommercialCustomer(customerId, name, address, phone, email, meterNumber);
        }

        if (dataManager.updateCustomer(customer)) {
            JOptionPane.showMessageDialog(this, "Customer updated successfully!", "Success",
                    JOptionPane.INFORMATION_MESSAGE);
            clearForm();
            refreshTable();
        } else {
            JOptionPane.showMessageDialog(this, "Customer not found!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Deletes a customer
     */
    private void deleteCustomer() {
        int selectedRow = customerTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a customer to delete!", "Warning",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String customerId = (String) tableModel.getValueAt(selectedRow, 0);

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this customer?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            if (dataManager.deleteCustomer(customerId)) {
                JOptionPane.showMessageDialog(this, "Customer deleted successfully!", "Success",
                        JOptionPane.INFORMATION_MESSAGE);
                clearForm();
                refreshTable();
            }
        }
    }

    /**
     * Clears the form
     */
    private void clearForm() {
        txtCustomerId.setText("");
        txtName.setText("");
        txtAddress.setText("");
        txtPhone.setText("");
        txtEmail.setText("");
        txtMeterNumber.setText("");
        cmbCustomerType.setSelectedIndex(0);
        customerTable.clearSelection();
    }

    /**
     * Loads selected customer into form
     */
    private void loadSelectedCustomer() {
        int selectedRow = customerTable.getSelectedRow();
        if (selectedRow != -1) {
            txtCustomerId.setText((String) tableModel.getValueAt(selectedRow, 0));
            txtName.setText((String) tableModel.getValueAt(selectedRow, 1));
            cmbCustomerType.setSelectedItem(tableModel.getValueAt(selectedRow, 2));
            txtPhone.setText((String) tableModel.getValueAt(selectedRow, 3));
            txtEmail.setText((String) tableModel.getValueAt(selectedRow, 4));
            txtMeterNumber.setText((String) tableModel.getValueAt(selectedRow, 5));
        }
    }

    /**
     * Validates input fields
     */
    private boolean validateInput() {
        if (txtCustomerId.getText().trim().isEmpty() ||
                txtName.getText().trim().isEmpty() ||
                txtPhone.getText().trim().isEmpty() ||
                txtMeterNumber.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all required fields!", "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    /**
     * Refreshes the table with current data
     */
    private void refreshTable() {
        tableModel.setRowCount(0);
        List<Customer> customers = dataManager.getAllCustomers();
        for (Customer customer : customers) {
            tableModel.addRow(new Object[] {
                    customer.getCustomerId(),
                    customer.getName(),
                    customer.getCustomerType(),
                    customer.getPhone(),
                    customer.getEmail(),
                    customer.getMeterNumber()
            });
        }
    }
}
