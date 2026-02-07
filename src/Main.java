import gui.MainWindow;
import services.DataManager;
import utils.SampleDataGenerator;
import javax.swing.SwingUtilities;

/**
 * Main entry point for the Electricity Bill Management System
 * Demonstrates OOP concepts: Encapsulation, Inheritance, Polymorphism, and
 * Abstraction
 */
public class Main {
    public static void main(String[] args) {
        // Generate sample data for demonstration (only on first run)
        DataManager dataManager = new DataManager();
        SampleDataGenerator.generateSampleData(dataManager);

        // Launch the GUI on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            MainWindow mainWindow = new MainWindow();
            mainWindow.setVisible(true);
        });
    }
}
