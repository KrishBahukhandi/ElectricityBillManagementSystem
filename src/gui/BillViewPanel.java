package gui;

import models.ElectricityBill;
import services.DataManager;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;

/**
 * Bill viewing panel
 */
public class BillViewPanel extends JPanel {
    private DataManager dataManager;
    private JTextField txtSearch;
    private JTable billTable;
    private DefaultTableModel tableModel;
    private JTextArea txtBillDetails;
    private JButton btnSearch, btnViewAll, btnViewDetails;

    public BillViewPanel(DataManager dataManager) {
        this.dataManager = dataManager;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        createSearchPanel();
        createTablePanel();
        createDetailsPanel();

        refreshTable();
    }

    /**
     * Creates the search panel
     */
    private void createSearchPanel() {
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                "Search Bills",
                0,
                0,
                new Font("Arial", Font.BOLD, 14)));

        searchPanel.add(new JLabel("Search:"));
        txtSearch = new JTextField(30);
        searchPanel.add(txtSearch);

        btnSearch = new JButton("Search");
        btnViewAll = new JButton("View All");

        btnSearch.addActionListener(e -> searchBills());
        btnViewAll.addActionListener(e -> refreshTable());

        searchPanel.add(btnSearch);
        searchPanel.add(btnViewAll);

        add(searchPanel, BorderLayout.NORTH);
    }

    /**
     * Creates the table panel
     */
    private void createTablePanel() {
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                "Bills List",
                0,
                0,
                new Font("Arial", Font.BOLD, 14)));

        String[] columns = { "Bill ID", "Customer ID", "Customer Name", "Month", "Units", "Amount (₹)", "Due Date",
                "Status" };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        billTable = new JTable(tableModel);
        billTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Set column widths
        billTable.getColumnModel().getColumn(0).setPreferredWidth(80);
        billTable.getColumnModel().getColumn(1).setPreferredWidth(80);
        billTable.getColumnModel().getColumn(2).setPreferredWidth(150);
        billTable.getColumnModel().getColumn(3).setPreferredWidth(80);
        billTable.getColumnModel().getColumn(4).setPreferredWidth(60);
        billTable.getColumnModel().getColumn(5).setPreferredWidth(90);
        billTable.getColumnModel().getColumn(6).setPreferredWidth(100);
        billTable.getColumnModel().getColumn(7).setPreferredWidth(80);

        JScrollPane scrollPane = new JScrollPane(billTable);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        add(tablePanel, BorderLayout.CENTER);
    }

    /**
     * Creates the details panel
     */
    private void createDetailsPanel() {
        JPanel detailsPanel = new JPanel(new BorderLayout());
        detailsPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                "Bill Details",
                0,
                0,
                new Font("Arial", Font.BOLD, 14)));

        txtBillDetails = new JTextArea(8, 40);
        txtBillDetails.setEditable(false);
        txtBillDetails.setFont(new Font("Monospaced", Font.PLAIN, 11));

        JScrollPane scrollPane = new JScrollPane(txtBillDetails);
        detailsPanel.add(scrollPane, BorderLayout.CENTER);

        btnViewDetails = new JButton("View Selected Bill Details");
        btnViewDetails.addActionListener(e -> viewBillDetails());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.add(btnViewDetails);
        detailsPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(detailsPanel, BorderLayout.SOUTH);
    }

    /**
     * Searches bills
     */
    private void searchBills() {
        String query = txtSearch.getText().trim();
        if (query.isEmpty()) {
            refreshTable();
            return;
        }

        tableModel.setRowCount(0);
        List<ElectricityBill> bills = dataManager.searchBills(query);

        for (ElectricityBill bill : bills) {
            addBillToTable(bill);
        }

        if (bills.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No bills found!", "Search Result", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    /**
     * Refreshes the table with all bills
     */
    private void refreshTable() {
        tableModel.setRowCount(0);
        List<ElectricityBill> bills = dataManager.getAllBills();

        for (ElectricityBill bill : bills) {
            addBillToTable(bill);
        }
    }

    /**
     * Adds a bill to the table
     */
    private void addBillToTable(ElectricityBill bill) {
        Object[] row = {
                bill.getBillId(),
                bill.getCustomerId(),
                bill.getCustomerName(),
                bill.getBillingMonth(),
                bill.getUnitsConsumed(),
                String.format("%.2f", bill.getAmount()),
                bill.getFormattedDueDate(),
                bill.getPaymentStatus()
        };
        tableModel.addRow(row);

        // Highlight overdue bills
        int rowIndex = tableModel.getRowCount() - 1;
        if (bill.isOverdue()) {
            // This would require a custom renderer, simplified for now
        }
    }

    /**
     * Views detailed bill information
     */
    private void viewBillDetails() {
        int selectedRow = billTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a bill to view!", "Warning",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String billId = (String) tableModel.getValueAt(selectedRow, 0);
        ElectricityBill bill = dataManager.findBillById(billId);

        if (bill != null) {
            StringBuilder details = new StringBuilder();
            details.append("═══════════════════════════════════════════════════\n");
            details.append("              ELECTRICITY BILL DETAILS\n");
            details.append("═══════════════════════════════════════════════════\n\n");
            details.append(String.format("Bill ID          : %s\n", bill.getBillId()));
            details.append(String.format("Customer ID      : %s\n", bill.getCustomerId()));
            details.append(String.format("Customer Name    : %s\n", bill.getCustomerName()));
            details.append(String.format("Billing Month    : %s\n\n", bill.getBillingMonth()));
            details.append("───────────────────────────────────────────────────\n");
            details.append(String.format("Previous Reading : %d\n", bill.getPreviousReading()));
            details.append(String.format("Current Reading  : %d\n", bill.getCurrentReading()));
            details.append(String.format("Units Consumed   : %d\n\n", bill.getUnitsConsumed()));
            details.append("───────────────────────────────────────────────────\n");
            details.append(String.format("Amount           : ₹%.2f\n", bill.getAmount()));
            details.append(String.format("Due Date         : %s\n", bill.getFormattedDueDate()));
            details.append(String.format("Payment Status   : %s\n", bill.getPaymentStatus()));

            if (bill.getPaymentStatus().equals("Paid")) {
                details.append(String.format("Payment Date     : %s\n", bill.getFormattedPaymentDate()));
            }

            if (bill.isOverdue()) {
                details.append("\n⚠ WARNING: This bill is OVERDUE!\n");
            }

            details.append("═══════════════════════════════════════════════════\n");

            txtBillDetails.setText(details.toString());
        }
    }

    /**
     * Public method to refresh bills when switching to this panel
     */
    public void refreshBills() {
        refreshTable();
    }
}
