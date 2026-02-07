package gui;

import models.ElectricityBill;
import services.DataManager;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

/**
 * Payment recording panel
 */
public class PaymentPanel extends JPanel {
    private DataManager dataManager;
    private JTable unpaidBillsTable;
    private DefaultTableModel tableModel;
    private JButton btnRecordPayment, btnRefresh;
    private JTextArea txtPaymentSummary;

    public PaymentPanel(DataManager dataManager) {
        this.dataManager = dataManager;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        createTablePanel();
        createSummaryPanel();

        refreshUnpaidBills();
    }

    /**
     * Creates the table panel for unpaid bills
     */
    private void createTablePanel() {
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                "Unpaid Bills",
                0,
                0,
                new Font("Arial", Font.BOLD, 14)));

        String[] columns = { "Bill ID", "Customer ID", "Customer Name", "Month", "Amount (₹)", "Due Date", "Status" };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        unpaidBillsTable = new JTable(tableModel);
        unpaidBillsTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(unpaidBillsTable);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnRecordPayment = new JButton("Record Payment");
        btnRefresh = new JButton("Refresh");

        btnRecordPayment.addActionListener(e -> recordPayment());
        btnRefresh.addActionListener(e -> refreshUnpaidBills());

        buttonPanel.add(btnRecordPayment);
        buttonPanel.add(btnRefresh);

        tablePanel.add(buttonPanel, BorderLayout.SOUTH);

        add(tablePanel, BorderLayout.CENTER);
    }

    /**
     * Creates the summary panel
     */
    private void createSummaryPanel() {
        JPanel summaryPanel = new JPanel(new BorderLayout());
        summaryPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                "Payment Summary",
                0,
                0,
                new Font("Arial", Font.BOLD, 14)));

        txtPaymentSummary = new JTextArea(6, 40);
        txtPaymentSummary.setEditable(false);
        txtPaymentSummary.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JScrollPane scrollPane = new JScrollPane(txtPaymentSummary);
        summaryPanel.add(scrollPane, BorderLayout.CENTER);

        add(summaryPanel, BorderLayout.SOUTH);
    }

    /**
     * Records payment for selected bill
     */
    private void recordPayment() {
        int selectedRow = unpaidBillsTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a bill to record payment!",
                    "Warning",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String billId = (String) tableModel.getValueAt(selectedRow, 0);
        ElectricityBill bill = dataManager.findBillById(billId);

        if (bill == null) {
            JOptionPane.showMessageDialog(this, "Bill not found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Show payment confirmation dialog
        String message = String.format(
                "Record payment for:\n\n" +
                        "Bill ID: %s\n" +
                        "Customer: %s\n" +
                        "Amount: ₹%.2f\n\n" +
                        "Confirm payment?",
                bill.getBillId(),
                bill.getCustomerName(),
                bill.getAmount());

        int confirm = JOptionPane.showConfirmDialog(this, message, "Confirm Payment", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            // Update bill status
            bill.setPaymentStatus("Paid");
            bill.setPaymentDate(LocalDate.now());

            if (dataManager.updateBill(bill)) {
                // Show success message
                String receipt = generateReceipt(bill);
                txtPaymentSummary.setText(receipt);

                JOptionPane.showMessageDialog(this,
                        "Payment recorded successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);

                // Refresh the table
                refreshUnpaidBills();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Error recording payment!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Generates a payment receipt
     */
    private String generateReceipt(ElectricityBill bill) {
        StringBuilder receipt = new StringBuilder();
        receipt.append("═══════════════════════════════════════════════════\n");
        receipt.append("                PAYMENT RECEIPT\n");
        receipt.append("═══════════════════════════════════════════════════\n\n");
        receipt.append(String.format("Bill ID          : %s\n", bill.getBillId()));
        receipt.append(String.format("Customer ID      : %s\n", bill.getCustomerId()));
        receipt.append(String.format("Customer Name    : %s\n", bill.getCustomerName()));
        receipt.append(String.format("Billing Month    : %s\n\n", bill.getBillingMonth()));
        receipt.append("───────────────────────────────────────────────────\n");
        receipt.append(String.format("Amount Paid      : ₹%.2f\n", bill.getAmount()));
        receipt.append(String.format("Payment Date     : %s\n", bill.getFormattedPaymentDate()));
        receipt.append(String.format("Payment Status   : %s\n", bill.getPaymentStatus()));
        receipt.append("───────────────────────────────────────────────────\n");
        receipt.append("\n         Thank you for your payment!\n");
        receipt.append("═══════════════════════════════════════════════════\n");

        return receipt.toString();
    }

    /**
     * Refreshes the unpaid bills table
     */
    private void refreshUnpaidBills() {
        tableModel.setRowCount(0);
        List<ElectricityBill> unpaidBills = dataManager.getUnpaidBills();

        for (ElectricityBill bill : unpaidBills) {
            Object[] row = {
                    bill.getBillId(),
                    bill.getCustomerId(),
                    bill.getCustomerName(),
                    bill.getBillingMonth(),
                    String.format("%.2f", bill.getAmount()),
                    bill.getFormattedDueDate(),
                    bill.isOverdue() ? "OVERDUE" : "Pending"
            };
            tableModel.addRow(row);
        }

        // Update summary
        updateSummary(unpaidBills);
    }

    /**
     * Updates the payment summary
     */
    private void updateSummary(List<ElectricityBill> unpaidBills) {
        int totalUnpaid = unpaidBills.size();
        int overdueCount = 0;
        double totalAmount = 0.0;
        double overdueAmount = 0.0;

        for (ElectricityBill bill : unpaidBills) {
            totalAmount += bill.getAmount();
            if (bill.isOverdue()) {
                overdueCount++;
                overdueAmount += bill.getAmount();
            }
        }

        StringBuilder summary = new StringBuilder();
        summary.append("═══════════════════════════════════════════════════\n");
        summary.append("            UNPAID BILLS SUMMARY\n");
        summary.append("═══════════════════════════════════════════════════\n");
        summary.append(String.format("Total Unpaid Bills    : %d\n", totalUnpaid));
        summary.append(String.format("Total Unpaid Amount   : ₹%.2f\n\n", totalAmount));
        summary.append(String.format("Overdue Bills         : %d\n", overdueCount));
        summary.append(String.format("Overdue Amount        : ₹%.2f\n", overdueAmount));
        summary.append("═══════════════════════════════════════════════════\n");

        txtPaymentSummary.setText(summary.toString());
    }

    /**
     * Public method to refresh payments when switching to this panel
     */
    public void refreshPayments() {
        refreshUnpaidBills();
    }
}
