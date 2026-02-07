package gui;

import models.*;
import services.*;
import javax.swing.*;
import java.awt.*;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Bill generation panel
 */
public class BillGenerationPanel extends JPanel {
    private DataManager dataManager;
    private BillCalculator billCalculator;
    private JComboBox<String> cmbCustomer;
    private JTextField txtBillingMonth, txtPreviousReading, txtCurrentReading;
    private JTextArea txtBillPreview;
    private JButton btnGenerate, btnClear;

    public BillGenerationPanel(DataManager dataManager, BillCalculator billCalculator) {
        this.dataManager = dataManager;
        this.billCalculator = billCalculator;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        createInputPanel();
        createPreviewPanel();
    }

    /**
     * Creates the input panel
     */
    private void createInputPanel() {
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                "Bill Information",
                0,
                0,
                new Font("Arial", Font.BOLD, 14)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Customer selection
        gbc.gridx = 0;
        gbc.gridy = 0;
        inputPanel.add(new JLabel("Select Customer:"), gbc);
        gbc.gridx = 1;
        cmbCustomer = new JComboBox<>();
        loadCustomers();
        inputPanel.add(cmbCustomer, gbc);

        // Billing month
        gbc.gridx = 0;
        gbc.gridy = 1;
        inputPanel.add(new JLabel("Billing Month (YYYY-MM):"), gbc);
        gbc.gridx = 1;
        txtBillingMonth = new JTextField(20);
        // Set default to current month
        YearMonth currentMonth = YearMonth.now();
        txtBillingMonth.setText(currentMonth.format(DateTimeFormatter.ofPattern("yyyy-MM")));
        inputPanel.add(txtBillingMonth, gbc);

        // Previous reading
        gbc.gridx = 0;
        gbc.gridy = 2;
        inputPanel.add(new JLabel("Previous Reading:"), gbc);
        gbc.gridx = 1;
        txtPreviousReading = new JTextField(20);
        inputPanel.add(txtPreviousReading, gbc);

        // Current reading
        gbc.gridx = 0;
        gbc.gridy = 3;
        inputPanel.add(new JLabel("Current Reading:"), gbc);
        gbc.gridx = 1;
        txtCurrentReading = new JTextField(20);
        txtCurrentReading.addActionListener(e -> calculatePreview());
        inputPanel.add(txtCurrentReading, gbc);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnGenerate = new JButton("Generate Bill");
        btnClear = new JButton("Clear");

        btnGenerate.addActionListener(e -> generateBill());
        btnClear.addActionListener(e -> clearForm());

        buttonPanel.add(btnGenerate);
        buttonPanel.add(btnClear);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        inputPanel.add(buttonPanel, gbc);

        add(inputPanel, BorderLayout.NORTH);
    }

    /**
     * Creates the preview panel
     */
    private void createPreviewPanel() {
        JPanel previewPanel = new JPanel(new BorderLayout());
        previewPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                "Bill Preview",
                0,
                0,
                new Font("Arial", Font.BOLD, 14)));

        txtBillPreview = new JTextArea(20, 40);
        txtBillPreview.setEditable(false);
        txtBillPreview.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JScrollPane scrollPane = new JScrollPane(txtBillPreview);
        previewPanel.add(scrollPane, BorderLayout.CENTER);

        add(previewPanel, BorderLayout.CENTER);
    }

    /**
     * Loads customers into the dropdown
     */
    private void loadCustomers() {
        cmbCustomer.removeAllItems();
        List<Customer> customers = dataManager.getAllCustomers();
        for (Customer customer : customers) {
            cmbCustomer.addItem(customer.getCustomerId() + " - " + customer.getName());
        }
    }

    /**
     * Calculates and displays bill preview
     */
    private void calculatePreview() {
        if (!validateInput()) {
            return;
        }

        try {
            String customerInfo = (String) cmbCustomer.getSelectedItem();
            if (customerInfo == null) {
                return;
            }

            String customerId = customerInfo.split(" - ")[0];
            Customer customer = dataManager.findCustomerById(customerId);

            int previousReading = Integer.parseInt(txtPreviousReading.getText().trim());
            int currentReading = Integer.parseInt(txtCurrentReading.getText().trim());
            int unitsConsumed = currentReading - previousReading;

            double amount = customer.calculateBillAmount(unitsConsumed);
            String breakdown = billCalculator.getBillBreakdown(customer, unitsConsumed);

            StringBuilder preview = new StringBuilder();
            preview.append("═══════════════════════════════════════════════════\n");
            preview.append("         ELECTRICITY BILL PREVIEW\n");
            preview.append("═══════════════════════════════════════════════════\n\n");
            preview.append(String.format("Customer ID    : %s\n", customer.getCustomerId()));
            preview.append(String.format("Customer Name  : %s\n", customer.getName()));
            preview.append(String.format("Customer Type  : %s\n", customer.getCustomerType()));
            preview.append(String.format("Meter Number   : %s\n", customer.getMeterNumber()));
            preview.append(String.format("Billing Month  : %s\n\n", txtBillingMonth.getText()));
            preview.append("───────────────────────────────────────────────────\n");
            preview.append(String.format("Previous Reading : %d\n", previousReading));
            preview.append(String.format("Current Reading  : %d\n", currentReading));
            preview.append(String.format("Units Consumed   : %d\n\n", unitsConsumed));
            preview.append("───────────────────────────────────────────────────\n");
            preview.append(breakdown);
            preview.append("───────────────────────────────────────────────────\n");
            preview.append(String.format("TOTAL AMOUNT     : ₹%.2f\n", amount));
            preview.append("═══════════════════════════════════════════════════\n");

            txtBillPreview.setText(preview.toString());

        } catch (NumberFormatException e) {
            txtBillPreview.setText("Invalid readings entered!");
        }
    }

    /**
     * Generates and saves the bill
     */
    private void generateBill() {
        if (!validateInput()) {
            return;
        }

        try {
            String customerInfo = (String) cmbCustomer.getSelectedItem();
            String customerId = customerInfo.split(" - ")[0];
            Customer customer = dataManager.findCustomerById(customerId);

            String billingMonth = txtBillingMonth.getText().trim();
            int previousReading = Integer.parseInt(txtPreviousReading.getText().trim());
            int currentReading = Integer.parseInt(txtCurrentReading.getText().trim());

            if (!billCalculator.validateReadings(previousReading, currentReading)) {
                JOptionPane.showMessageDialog(this,
                        "Invalid readings! Current reading must be greater than previous reading.",
                        "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            String billId = BillCalculator.generateBillId(dataManager.getBillCount());
            ElectricityBill bill = billCalculator.generateBill(customer, billId, billingMonth,
                    previousReading, currentReading);

            if (dataManager.addBill(bill)) {
                JOptionPane.showMessageDialog(this,
                        String.format("Bill generated successfully!\nBill ID: %s\nAmount: ₹%.2f",
                                bill.getBillId(), bill.getAmount()),
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "Error generating bill!", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid readings!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Validates input
     */
    private boolean validateInput() {
        if (cmbCustomer.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Please select a customer!", "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }

        if (txtBillingMonth.getText().trim().isEmpty() ||
                txtPreviousReading.getText().trim().isEmpty() ||
                txtCurrentReading.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields!", "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;
    }

    /**
     * Clears the form
     */
    private void clearForm() {
        txtBillingMonth.setText(YearMonth.now().format(DateTimeFormatter.ofPattern("yyyy-MM")));
        txtPreviousReading.setText("");
        txtCurrentReading.setText("");
        txtBillPreview.setText("");
        loadCustomers();
    }

    /**
     * Refreshes the customer dropdown
     * Call this method when switching to this panel to ensure latest customers are
     * shown
     */
    public void refreshCustomers() {
        loadCustomers();
    }
}
