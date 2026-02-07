package gui;

import services.*;
import javax.swing.*;
import java.awt.*;

/**
 * Main application window with tabbed interface
 */
public class MainWindow extends JFrame {
    private DataManager dataManager;
    private BillCalculator billCalculator;
    private JTabbedPane tabbedPane;
    private DashboardPanel dashboardPanel;
    private BillGenerationPanel billGenerationPanel;
    private BillViewPanel billViewPanel;
    private PaymentPanel paymentPanel;

    public MainWindow() {
        // Initialize services
        dataManager = new DataManager();
        billCalculator = new BillCalculator();

        // Set up the frame
        setTitle("Electricity Bill Management System");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Create menu bar
        createMenuBar();

        // Create tabbed pane
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.PLAIN, 14));

        // Create panels
        dashboardPanel = new DashboardPanel(dataManager);
        billGenerationPanel = new BillGenerationPanel(dataManager, billCalculator);
        billViewPanel = new BillViewPanel(dataManager);
        paymentPanel = new PaymentPanel(dataManager);

        // Add panels
        tabbedPane.addTab("📊 Dashboard", dashboardPanel);
        tabbedPane.addTab("🏠 Customers", new CustomerPanel(dataManager));
        tabbedPane.addTab("📄 Generate Bill", billGenerationPanel);
        tabbedPane.addTab("📈 View Bills", billViewPanel);
        tabbedPane.addTab("💰 Payments", paymentPanel);

        // Add change listener to refresh panels when tabs are switched
        tabbedPane.addChangeListener(e -> {
            int selectedIndex = tabbedPane.getSelectedIndex();
            // Refresh Dashboard when switching to it (index 0)
            if (selectedIndex == 0) {
                dashboardPanel.refreshDashboard();
            }
            // Refresh Generate Bill panel when switching to it (index 2)
            else if (selectedIndex == 2) {
                billGenerationPanel.refreshCustomers();
            }
            // Refresh View Bills panel when switching to it (index 3)
            else if (selectedIndex == 3) {
                billViewPanel.refreshBills();
            }
            // Refresh Payments panel when switching to it (index 4)
            else if (selectedIndex == 4) {
                paymentPanel.refreshPayments();
            }
        });

        // Add tabbed pane to frame
        add(tabbedPane);

        // Set look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            SwingUtilities.updateComponentTreeUI(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Creates the menu bar
     */
    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        // File menu
        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);

        // Help menu
        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> showAboutDialog());
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(helpMenu);

        setJMenuBar(menuBar);
    }

    /**
     * Shows the about dialog
     */
    private void showAboutDialog() {
        JOptionPane.showMessageDialog(this,
                "Electricity Bill Management System\n\n" +
                        "A comprehensive billing system demonstrating OOP concepts:\n" +
                        "• Encapsulation\n" +
                        "• Inheritance\n" +
                        "• Polymorphism\n" +
                        "• Abstraction\n\n" +
                        "Version 1.0",
                "About",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
