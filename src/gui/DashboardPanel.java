package gui;

import models.*;
import services.*;
import org.jfree.chart.*;
import org.jfree.chart.plot.*;
import org.jfree.data.category.*;
import org.jfree.data.general.*;
import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;

/**
 * Dashboard panel with charts and statistics
 */
public class DashboardPanel extends JPanel {
    private DataManager dataManager;
    private JPanel statsPanel;
    private JPanel chartsPanel;

    // Statistics labels
    private JLabel lblTotalCustomers;
    private JLabel lblTotalRevenue;
    private JLabel lblUnpaidBills;
    private JLabel lblUnpaidAmount;
    private JLabel lblResidentialCustomers;
    private JLabel lblCommercialCustomers;

    public DashboardPanel(DataManager dataManager) {
        this.dataManager = dataManager;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        createStatsPanel();
        createChartsPanel();

        refreshDashboard();
    }

    /**
     * Creates the statistics summary panel
     */
    private void createStatsPanel() {
        statsPanel = new JPanel(new GridLayout(2, 3, 10, 10));
        statsPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                "📊 Key Statistics",
                0,
                0,
                new Font("Arial", Font.BOLD, 16)));

        // Create stat cards
        JPanel customerCard = createStatCard("👥 Total Customers", "0", new Color(52, 152, 219));
        JPanel revenueCard = createStatCard("💰 Total Revenue", "₹0.00", new Color(46, 204, 113));
        JPanel unpaidBillsCard = createStatCard("📄 Unpaid Bills", "0", new Color(230, 126, 34));
        JPanel unpaidAmountCard = createStatCard("⚠️ Unpaid Amount", "₹0.00", new Color(231, 76, 60));
        JPanel residentialCard = createStatCard("🏠 Residential", "0", new Color(155, 89, 182));
        JPanel commercialCard = createStatCard("🏢 Commercial", "0", new Color(52, 73, 94));

        lblTotalCustomers = (JLabel) customerCard.getComponent(1);
        lblTotalRevenue = (JLabel) revenueCard.getComponent(1);
        lblUnpaidBills = (JLabel) unpaidBillsCard.getComponent(1);
        lblUnpaidAmount = (JLabel) unpaidAmountCard.getComponent(1);
        lblResidentialCustomers = (JLabel) residentialCard.getComponent(1);
        lblCommercialCustomers = (JLabel) commercialCard.getComponent(1);

        statsPanel.add(customerCard);
        statsPanel.add(revenueCard);
        statsPanel.add(unpaidBillsCard);
        statsPanel.add(unpaidAmountCard);
        statsPanel.add(residentialCard);
        statsPanel.add(commercialCard);

        add(statsPanel, BorderLayout.NORTH);
    }

    /**
     * Creates a statistics card
     */
    private JPanel createStatCard(String title, String value, Color color) {
        JPanel card = new JPanel(new BorderLayout(5, 5));
        card.setBackground(color);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color.darker(), 2),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 24));
        valueLabel.setForeground(Color.WHITE);
        valueLabel.setHorizontalAlignment(SwingConstants.CENTER);

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    /**
     * Creates the charts panel
     */
    private void createChartsPanel() {
        chartsPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        chartsPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));

        add(chartsPanel, BorderLayout.CENTER);
    }

    /**
     * Updates statistics
     */
    private void updateStatistics() {
        List<Customer> customers = dataManager.getAllCustomers();
        List<ElectricityBill> allBills = dataManager.getAllBills();
        List<ElectricityBill> unpaidBills = dataManager.getUnpaidBills();

        // Count customers by type
        int residentialCount = 0;
        int commercialCount = 0;
        for (Customer customer : customers) {
            if (customer.getCustomerType().equals("Residential")) {
                residentialCount++;
            } else {
                commercialCount++;
            }
        }

        // Calculate revenue
        double totalRevenue = 0.0;
        double unpaidAmount = 0.0;

        for (ElectricityBill bill : allBills) {
            totalRevenue += bill.getAmount();
        }

        for (ElectricityBill bill : unpaidBills) {
            unpaidAmount += bill.getAmount();
        }

        // Update labels
        lblTotalCustomers.setText(String.valueOf(customers.size()));
        lblTotalRevenue.setText(String.format("₹%.2f", totalRevenue));
        lblUnpaidBills.setText(String.valueOf(unpaidBills.size()));
        lblUnpaidAmount.setText(String.format("₹%.2f", unpaidAmount));
        lblResidentialCustomers.setText(String.valueOf(residentialCount));
        lblCommercialCustomers.setText(String.valueOf(commercialCount));
    }

    /**
     * Creates revenue chart
     */
    private ChartPanel createRevenueChart() {
        List<ElectricityBill> bills = dataManager.getAllBills();

        // Group bills by month
        Map<String, Double> monthlyRevenue = new TreeMap<>();
        for (ElectricityBill bill : bills) {
            String month = bill.getBillingMonth();
            monthlyRevenue.put(month, monthlyRevenue.getOrDefault(month, 0.0) + bill.getAmount());
        }

        // Create dataset
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        for (Map.Entry<String, Double> entry : monthlyRevenue.entrySet()) {
            dataset.addValue(entry.getValue(), "Revenue", entry.getKey());
        }

        // Create chart
        JFreeChart chart = ChartFactory.createBarChart(
                "Monthly Revenue",
                "Month",
                "Revenue (₹)",
                dataset,
                PlotOrientation.VERTICAL,
                false,
                true,
                false);

        // Customize chart
        chart.setBackgroundPaint(Color.WHITE);
        CategoryPlot plot = chart.getCategoryPlot();
        plot.setBackgroundPaint(new Color(245, 245, 245));
        plot.getRenderer().setSeriesPaint(0, new Color(46, 204, 113));

        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                "Revenue Trends",
                0,
                0,
                new Font("Arial", Font.BOLD, 12)));

        return chartPanel;
    }

    /**
     * Creates customer distribution chart
     */
    private ChartPanel createCustomerDistributionChart() {
        List<Customer> customers = dataManager.getAllCustomers();

        // Count by type
        int residentialCount = 0;
        int commercialCount = 0;
        for (Customer customer : customers) {
            if (customer.getCustomerType().equals("Residential")) {
                residentialCount++;
            } else {
                commercialCount++;
            }
        }

        // Create dataset
        DefaultPieDataset<String> dataset = new DefaultPieDataset<>();
        if (residentialCount > 0) {
            dataset.setValue("Residential", residentialCount);
        }
        if (commercialCount > 0) {
            dataset.setValue("Commercial", commercialCount);
        }

        // Handle empty data
        if (residentialCount == 0 && commercialCount == 0) {
            dataset.setValue("No Data", 1);
        }

        // Create chart
        JFreeChart chart = ChartFactory.createPieChart(
                "Customer Distribution",
                dataset,
                true,
                true,
                false);

        // Customize chart
        chart.setBackgroundPaint(Color.WHITE);
        @SuppressWarnings("unchecked")
        PiePlot<String> plot = (PiePlot<String>) chart.getPlot();
        plot.setBackgroundPaint(new Color(245, 245, 245));
        plot.setSectionPaint("Residential", new Color(155, 89, 182));
        plot.setSectionPaint("Commercial", new Color(52, 73, 94));
        plot.setSectionPaint("No Data", Color.LIGHT_GRAY);

        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                "Customer Types",
                0,
                0,
                new Font("Arial", Font.BOLD, 12)));

        return chartPanel;
    }

    /**
     * Creates payment status chart
     */
    private ChartPanel createPaymentStatusChart() {
        List<ElectricityBill> allBills = dataManager.getAllBills();

        // Count by status
        int paidCount = 0;
        int unpaidCount = 0;

        for (ElectricityBill bill : allBills) {
            if (bill.getPaymentStatus().equals("Paid")) {
                paidCount++;
            } else {
                unpaidCount++;
            }
        }

        // Create dataset
        DefaultPieDataset<String> dataset = new DefaultPieDataset<>();
        if (paidCount > 0) {
            dataset.setValue("Paid", paidCount);
        }
        if (unpaidCount > 0) {
            dataset.setValue("Unpaid", unpaidCount);
        }

        // Handle empty data
        if (paidCount == 0 && unpaidCount == 0) {
            dataset.setValue("No Data", 1);
        }

        // Create chart
        JFreeChart chart = ChartFactory.createPieChart(
                "Payment Status",
                dataset,
                true,
                true,
                false);

        // Customize chart
        chart.setBackgroundPaint(Color.WHITE);
        @SuppressWarnings("unchecked")
        PiePlot<String> plot = (PiePlot<String>) chart.getPlot();
        plot.setBackgroundPaint(new Color(245, 245, 245));
        plot.setSectionPaint("Paid", new Color(46, 204, 113));
        plot.setSectionPaint("Unpaid", new Color(231, 76, 60));
        plot.setSectionPaint("No Data", Color.LIGHT_GRAY);

        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                "Payment Status",
                0,
                0,
                new Font("Arial", Font.BOLD, 12)));

        return chartPanel;
    }

    /**
     * Refreshes the dashboard
     */
    public void refreshDashboard() {
        // Update statistics
        updateStatistics();

        // Refresh charts
        chartsPanel.removeAll();
        chartsPanel.add(createRevenueChart());
        chartsPanel.add(createCustomerDistributionChart());
        chartsPanel.add(createPaymentStatusChart());
        chartsPanel.revalidate();
        chartsPanel.repaint();
    }
}
