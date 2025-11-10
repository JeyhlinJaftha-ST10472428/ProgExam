import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class ProductSalesApp extends JFrame {
    private JTextArea textArea;
    private JLabel lblYearsProcessed;
    private JButton btnLoad, btnSave;

    private ProductSales sales = new ProductSales();

    public ProductSalesApp() {
        super("Product Sales Application");
        setLayout(new FlowLayout()); // simple layout

        // Create components
        btnLoad = new JButton("Load Product Data");
        btnSave = new JButton("Save Product Data");
        textArea = new JTextArea(10, 30);
        lblYearsProcessed = new JLabel("Years Processed: 0");

        // Add components to frame
        add(btnLoad);
        add(btnSave);
        add(new JScrollPane(textArea)); // scroll bar for text
        add(lblYearsProcessed);

        // Button actions
        btnLoad.addActionListener(e -> loadData());
        btnSave.addActionListener(e -> saveData());

        // Build menu
        createMenu();

        // Frame settings
        setSize(400, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    // Menu bar creation
    private void createMenu() {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);

        JMenu toolsMenu = new JMenu("Tools");
        JMenuItem loadItem = new JMenuItem("Load Product Data");
        JMenuItem saveItem = new JMenuItem("Save Product Data");
        JMenuItem clearItem = new JMenuItem("Clear");

        loadItem.addActionListener(e -> loadData());
        saveItem.addActionListener(e -> saveData());
        clearItem.addActionListener(e -> clearData());

        toolsMenu.add(loadItem);
        toolsMenu.add(saveItem);
        toolsMenu.add(clearItem);

        menuBar.add(fileMenu);
        menuBar.add(toolsMenu);

        setJMenuBar(menuBar);
    }

    // Logic methods
    private void loadData() {
        int total = sales.GetTotalSales();
        double avg = sales.GetAverageSales();
        int over = sales.GetSalesOverLimit();
        int under = sales.GetSalesUnderLimit();
        int years = sales.GetProductsProcessed();

        textArea.setText("Total Sales: " + total +
                "\nAverage Sales: " + avg +
                "\nSales over limit: " + over +
                "\nSales under limit: " + under);
        lblYearsProcessed.setText("Years Processed: " + years);
    }

    private void saveData() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("data.txt"))) {
            writer.println("DATA LOG");
            writer.println("***************");
            writer.println(textArea.getText());
            JOptionPane.showMessageDialog(this, "Data saved to data.txt");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error saving file");
        }
    }

    private void clearData() {
        textArea.setText("");
        lblYearsProcessed.setText("Years Processed: 0");
    }

    public static void main(String[] args) {
        new ProductSalesApp();
    }
}
