import javax.swing.*;
import java.awt.*;
import java.util.List;

public class AdminPage {

    public static void showAdminPage() {
        JFrame frame = new JFrame("Admin Page");
        frame.setSize(1000, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

       
        JPanel mainPanel = new JPanel(new CardLayout());
        JPanel productListPanel = createProductListPanel();
        JPanel createProductPanel = createProductCreationPanel();
        JPanel viewSalesPanel = createSalesViewPanel(frame);
        JPanel viewInventoryPanel = createInventoryViewPanel(frame);

        // Navigation panel at the top
        JPanel navigationPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton productsButton = new JButton("Products");
        JButton createProductButton = new JButton("Create Product");
        JButton viewSalesButton = new JButton("View Sales/Delivery");
        JButton viewInventoryButton = new JButton("View Inventory");

        navigationPanel.add(productsButton);
        navigationPanel.add(createProductButton);
        navigationPanel.add(viewSalesButton);
        navigationPanel.add(viewInventoryButton);

        // Add navigation panel to the frame
        frame.add(navigationPanel, BorderLayout.NORTH);

        
        mainPanel.add(productListPanel, "Products");
        mainPanel.add(createProductPanel, "Create Product");
        mainPanel.add(viewSalesPanel, "View Sales");
        mainPanel.add(viewInventoryPanel, "View Inventory");

        // Add the main panel to the frame
        frame.add(mainPanel, BorderLayout.CENTER);

        CardLayout cardLayout = (CardLayout) mainPanel.getLayout();

        productsButton.addActionListener(e -> cardLayout.show(mainPanel, "Products"));
        createProductButton.addActionListener(e -> cardLayout.show(mainPanel, "Create Product"));
        viewSalesButton.addActionListener(e -> cardLayout.show(mainPanel, "View Sales"));
        viewInventoryButton.addActionListener(e -> cardLayout.show(mainPanel, "View Inventory"));

        
        frame.setVisible(true);
    }

    private static JPanel createProductListPanel() {
        JPanel productListPanel = new JPanel(new BorderLayout());

        // Fetch products from the database
        List<DatabaseConnector.Product> products = DatabaseConnector.getProducts();

        // Define table columns
        String[] columnNames = {"Product Name", "Product Price", "Storage", "RAM", "Color", "Operating System", "Release Date"};

        // Create a 2D array for table data
        Object[][] productData = new Object[products.size()][columnNames.length];
        for (int i = 0; i < products.size(); i++) {
            DatabaseConnector.Product product = products.get(i);
            productData[i][0] = product.getModelName();
            productData[i][1] = product.getPrice();
            productData[i][2] = product.getStorage();
            productData[i][3] = product.getRam();
            productData[i][4] = product.getColor();
            productData[i][5] = product.getOperatingSystem();
            productData[i][6] = product.getReleaseDate();
        }

        // Create JTable for products
        JTable productTable = new JTable(productData, columnNames);
        productTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(productTable);

        // Add table to the product list panel
        productListPanel.add(new JLabel("Available Products:", SwingConstants.CENTER), BorderLayout.NORTH);
        productListPanel.add(scrollPane, BorderLayout.CENTER);

        // Panel for actions on the right side
        JPanel actionPanel = new JPanel();
        actionPanel.setLayout(new BoxLayout(actionPanel, BoxLayout.Y_AXIS));
        actionPanel.setBorder(BorderFactory.createTitledBorder("Actions"));

        JButton updateButton = new JButton("Update Selected Product");
        JButton deleteButton = new JButton("Delete Selected Product");

        actionPanel.add(Box.createVerticalStrut(100));
        actionPanel.add(updateButton);
        actionPanel.add(Box.createVerticalStrut(20)); 
        actionPanel.add(deleteButton);

        productListPanel.add(actionPanel, BorderLayout.EAST);

        // Update button action
        updateButton.addActionListener(e -> {
            int selectedRow = productTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(null, "Please select a product to update");
                return;
            }
        
            DatabaseConnector.Product product = products.get(selectedRow);
        
            // Create input fields for all product attributes, including model name
            JTextField updatedModelName = new JTextField(product.getModelName());
            JTextField updatedPrice = new JTextField(product.getPrice());
            JTextField updatedStorage = new JTextField(product.getStorage());
            JTextField updatedRam = new JTextField(String.valueOf(product.getRam()));
            JTextField updatedColor = new JTextField(product.getColor());
            JTextField updatedOs = new JTextField(product.getOperatingSystem());
            JTextField updatedReleaseDate = new JTextField(product.getReleaseDate());
        
            Object[] message = {
                "Model Name:", updatedModelName,
                "Price:", updatedPrice,
                "Storage:", updatedStorage,
                "RAM:", updatedRam,
                "Color:", updatedColor,
                "Operating System:", updatedOs,
                "Release Date:", updatedReleaseDate
            };
        
            int option = JOptionPane.showConfirmDialog(null, message, "Update Product", JOptionPane.OK_CANCEL_OPTION);
            if (option == JOptionPane.OK_OPTION) {
                // Update product object with new values from input fields
                product.setModelName(updatedModelName.getText());
                product.setPrice(updatedPrice.getText());
                product.setStorage(updatedStorage.getText());
                product.setRam(Integer.parseInt(updatedRam.getText()));
                product.setColor(updatedColor.getText());
                product.setOperatingSystem(updatedOs.getText());
                product.setReleaseDate(updatedReleaseDate.getText());
        
                // Call the update method to update the product in the database
                if (DatabaseConnector.updateProduct(product)) {
                    JOptionPane.showMessageDialog(null, "Product updated successfully!");
                    showAdminPage(); // Refresh the admin page to show updated product list
                } else {
                    JOptionPane.showMessageDialog(null, "Failed to update product");
                }
            }
        });
        

        // Delete button action
        deleteButton.addActionListener(e -> {
            int selectedRow = productTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(null, "Please select a product to delete");
                return;
            }

            DatabaseConnector.Product product = products.get(selectedRow);
            if (DatabaseConnector.deleteProduct(product.getId())) {
                JOptionPane.showMessageDialog(null, "Product deleted successfully!");
                showAdminPage();
            } else {
                JOptionPane.showMessageDialog(null, "Failed to delete product");
            }
        });

        return productListPanel;
    }

    private static JPanel createProductCreationPanel() {
        JPanel createProductPanel = new JPanel(new GridLayout(8, 2, 10, 10));
        createProductPanel.setBorder(BorderFactory.createTitledBorder("Create New Product"));

        // Create input fields for creating a product
        JTextField modelNameField = new JTextField(20);
        JTextField priceField = new JTextField(20);
        JTextField storageField = new JTextField(20);
        JTextField ramField = new JTextField(20);
        JTextField colorField = new JTextField(20);
        JTextField osField = new JTextField(20);
        JTextField releaseDateField = new JTextField(20);

        JButton submitButton = new JButton("Create Product");

        createProductPanel.add(new JLabel("Model Name:"));
        createProductPanel.add(modelNameField);
        createProductPanel.add(new JLabel("Price:"));
        createProductPanel.add(priceField);
        createProductPanel.add(new JLabel("Storage:"));
        createProductPanel.add(storageField);
        createProductPanel.add(new JLabel("RAM:"));
        createProductPanel.add(ramField);
        createProductPanel.add(new JLabel("Color:"));
        createProductPanel.add(colorField);
        createProductPanel.add(new JLabel("Operating System:"));
        createProductPanel.add(osField);
        createProductPanel.add(new JLabel("Release Date:"));
        createProductPanel.add(releaseDateField);
        createProductPanel.add(submitButton);

        // Submit button action for creating a product
        submitButton.addActionListener(e -> {
            String modelName = modelNameField.getText();
            String price = priceField.getText();
            String storage = storageField.getText();
            String ram = ramField.getText();
            String color = colorField.getText();
            String os = osField.getText();
            String releaseDate = releaseDateField.getText();

            if (modelName.isEmpty() || price.isEmpty() || storage.isEmpty() || ram.isEmpty() || color.isEmpty() || os.isEmpty() || releaseDate.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill in all fields");
                return;
            }

            DatabaseConnector.Product newProduct = new DatabaseConnector.Product(
                    modelName, price, storage, Integer.parseInt(ram), color, os, releaseDate);

            if (DatabaseConnector.addProduct(newProduct)) {
                JOptionPane.showMessageDialog(null, "Product created successfully!");
                showAdminPage();
            } else {
                JOptionPane.showMessageDialog(null, "Failed to create product");
            }
        });

        return createProductPanel;
    }

    private static JPanel createSalesViewPanel(JFrame frame) {
        JPanel salesPanel = new JPanel(new BorderLayout());

        // Fetch delivery details from the database
        List<DatabaseConnector.DeliveryDetail> deliveryDetails = DatabaseConnector.getDeliveryDetails();

        // Define table columns for delivery details
        String[] deliveryColumns = {"Delivery ID", "Tracking Number", "Delivery Method", "Expected Delivery Date", "Delivery Status", "Date of Sale", "Customer Name", "Delivery City", "Delivery Country"};

        // Create a 2D array for table data
        Object[][] deliveryData = new Object[deliveryDetails.size()][deliveryColumns.length];
        for (int i = 0; i < deliveryDetails.size(); i++) {
            DatabaseConnector.DeliveryDetail detail = deliveryDetails.get(i);
            deliveryData[i][0] = detail.getDeliveryId();
            deliveryData[i][1] = detail.getTrackingNumber();
            deliveryData[i][2] = detail.getDeliveryMethod();
            deliveryData[i][3] = detail.getExpectedDeliveryDate();
            deliveryData[i][4] = detail.getDeliveryStatus();
            deliveryData[i][5] = detail.getDateOfSale();
            deliveryData[i][6] = detail.getCustomerName();
            deliveryData[i][7] = detail.getDeliveryCity();
            deliveryData[i][8] = detail.getDeliveryCountry();
        }

        // Create JTable for delivery details
        JTable deliveryTable = new JTable(deliveryData, deliveryColumns);
        JScrollPane deliveryScrollPane = new JScrollPane(deliveryTable);

        // Add table to the sales panel
        salesPanel.add(new JLabel("Delivery Details:", SwingConstants.CENTER), BorderLayout.NORTH);
        salesPanel.add(deliveryScrollPane, BorderLayout.CENTER);

        return salesPanel;
    }

    private static JPanel createInventoryViewPanel(JFrame frame) {
        JPanel inventoryPanel = new JPanel(new BorderLayout());

        // Fetch inventory details from the database
        List<DatabaseConnector.InventoryDetail> inventoryDetails = DatabaseConnector.getInventoryDetails();

        // Define table columns for inventory details
        String[] inventoryColumns = {"Inventory ID", "Smartphone Model", "Storage", "RAM", "Color", "Smartphone Price", "Available Stock"};

        // Create a 2D array for table data
        Object[][] inventoryData = new Object[inventoryDetails.size()][inventoryColumns.length];
        for (int i = 0; i < inventoryDetails.size(); i++) {
            DatabaseConnector.InventoryDetail detail = inventoryDetails.get(i);
            inventoryData[i][0] = detail.getInventoryId();
            inventoryData[i][1] = detail.getSmartphoneModel();
            inventoryData[i][2] = detail.getStorage();
            inventoryData[i][3] = detail.getRam();
            inventoryData[i][4] = detail.getColor();
            inventoryData[i][5] = detail.getSmartphonePrice();
            inventoryData[i][6] = detail.getAvailableStock();
        }

        // Create JTable for inventory details
        JTable inventoryTable = new JTable(inventoryData, inventoryColumns);
        JScrollPane inventoryScrollPane = new JScrollPane(inventoryTable);

        // Add table to the inventory panel
        inventoryPanel.add(new JLabel("Inventory Details:", SwingConstants.CENTER), BorderLayout.NORTH);
        inventoryPanel.add(inventoryScrollPane, BorderLayout.CENTER);

        return inventoryPanel;
    }

    
}
