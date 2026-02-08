import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseConnector {
    private static final String URL = "jdbc:sqlserver://HP\\MSSQLSERVER03:53535;databaseName=javasqlfinal;integratedSecurity=true;encrypt=true;trustServerCertificate=true;";

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    // Method to add a new customer to the database
    public static boolean addCustomer(String firstName, String lastName, String email, String country, String city,
                                       String zipcode, String username, String password) {
        // Default role for a new customer
        String role = "customer";
        String query = "INSERT INTO Customers (first_name, last_name, email, country, city, zipcode, username, password, role) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
 
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            // Set the values for the query parameters
            preparedStatement.setString(1, firstName);
            preparedStatement.setString(2, lastName);
            preparedStatement.setString(3, email);
            preparedStatement.setString(4, country);
            preparedStatement.setString(5, city);
            preparedStatement.setString(6, zipcode);
            preparedStatement.setString(7, username);
            preparedStatement.setString(8, password);
            preparedStatement.setString(9, role);

            // Execute the query
            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0; // Return true if the customer was successfully added

        } catch (SQLException e) {
            System.out.println("Error adding customer.");
            e.printStackTrace();
        }
        return false; // Return false if an error occurs
    }

    // Validate user credentials
    public static boolean validateUser(String username, String password) {
        String query = "SELECT COUNT(*) FROM Customers WHERE username = ? AND password = ?";
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error validating user.");
            e.printStackTrace();
        }
        return false;
    }

    // Get user role
    public static String getUserRole(String username) {
        String query = "SELECT role FROM Customers WHERE username = ?";
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, username);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getString("role");
                }
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving user role.");
            e.printStackTrace();
        }
        return "customer"; // Default role if not found
    }

    // Product class to represent a smartphone
    public static class Product {
        private int smartphone_id;
        private String modelName;
        private String price;
        private String storage;
        private int ram;
        private String color;
        private String operatingSystem;
        private String releaseDate;

        public Product(int smartphone_id, String modelName, String price, String storage, int ram, String color, String operatingSystem,
                       String releaseDate) {
            this.smartphone_id = smartphone_id;
            this.modelName = modelName;
            this.price = price;
            this.storage = storage;
            this.ram = ram;
            this.color = color;
            this.operatingSystem = operatingSystem;
            this.releaseDate = releaseDate;
        }

        public Product(String modelName, String price, String storage, int ram, String color,
                   String operatingSystem, String releaseDate) {
        this.modelName = modelName;
        this.price = price;
        this.storage = storage;
        this.ram = ram;
        this.color = color;
        this.operatingSystem = operatingSystem;
        this.releaseDate = releaseDate;
    }


        // Getters
        public int getId() {
            return smartphone_id;
        }

        public String getModelName() {
            return modelName;
        }

        public String getPrice() {
            return price;
        }

        public String getStorage() {
            return storage;
        }

        public int getRam() {
            return ram;
        }

        public String getColor() {
            return color;
        }

        public String getOperatingSystem() {
            return operatingSystem;
        }

        public String getReleaseDate() {
            return releaseDate;
        }

        public void setModelName(String modelName) {
            this.modelName = modelName;
        }

        public void setPrice(String price) {
            this.price = price;
        }

        public void setStorage(String storage) {
            this.storage = storage;
        }

        public void setRam(int ram) {
            this.ram = ram;
        }

        public void setColor(String color) {
            this.color = color;
        }

        public void setOperatingSystem(String operatingSystem) {
            this.operatingSystem = operatingSystem;
        }

        public void setReleaseDate(String releaseDate) {
            this.releaseDate = releaseDate;
        }

        @Override
        public String toString() {
            return "Product{" +
                    "modelName='" + modelName + '\'' +
                    ", price='" + price + '\'' +
                    ", storage='" + storage + '\'' +
                    ", ram=" + ram +
                    ", color='" + color + '\'' +
                    ", operatingSystem='" + operatingSystem + '\'' +
                    ", releaseDate='" + releaseDate + '\'' +
                    '}';
        }
    }

    // Get products as a List of Product objects
    public static List<Product> getProducts() {
        String query = "SELECT smartphone_id, model_name, Price, storage, ram, color, operating_system, release_date FROM Smartphones";

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            List<Product> productList = new ArrayList<>();

            while (resultSet.next()) {
                int smartphone_id = resultSet.getInt("smartphone_id");
                String modelName = resultSet.getString("model_name");
                String price = String.valueOf(resultSet.getBigDecimal("Price"));
                String storage = resultSet.getString("storage");
                int ram = resultSet.getInt("ram");
                String color = resultSet.getString("color");
                String operatingSystem = resultSet.getString("operating_system");
                String releaseDate = resultSet.getDate("release_date") != null
                        ? resultSet.getDate("release_date").toString()
                        : "N/A";

                Product product = new Product(smartphone_id, modelName, price, storage, ram, color, operatingSystem, releaseDate);
                productList.add(product);
            }

            return productList;

        } catch (SQLException e) {
            System.out.println("Error retrieving products.");
            e.printStackTrace();
        }
        return new ArrayList<>(); // Return empty list if an error occurs
    }

    // Modify the addProduct method to accept a Product object
    public static boolean addProduct(Product product) {
        String query = "INSERT INTO smartphones (model_name, Price, storage, ram, color, operating_system, release_date) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, product.getModelName());
            preparedStatement.setBigDecimal(2, new BigDecimal(product.getPrice()));
            preparedStatement.setString(3, product.getStorage());
            preparedStatement.setInt(4, product.getRam());
            preparedStatement.setString(5, product.getColor());
            preparedStatement.setString(6, product.getOperatingSystem());
            preparedStatement.setString(7, product.getReleaseDate());

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0; // Return true if the product was successfully added

        } catch (SQLException e) {
            System.out.println("Error adding product.");
            e.printStackTrace();
        }
        return false; // Return false if an error occurs
    }

    // Method to delete a product from the database
    public static boolean deleteProduct(int id) {
        String query = "DELETE FROM smartphones WHERE smartphone_id = ?";

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, id); // Use the product ID for deletion

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0; // Return true if the product was successfully deleted

        } catch (SQLException e) {
            System.out.println("Error deleting product.");
            e.printStackTrace();
        }
        return false; // Return false if an error occurs
    }

    // Update product details
    public static boolean updateProduct(Product product) {
        String sql = "UPDATE smartphones SET model_name = ?, Price = ?, storage = ?, ram = ?, color = ?, operating_system = ?, release_date = ? WHERE smartphone_id = ?";
    
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
    
            statement.setString(1, product.getModelName()); // Set model name
            statement.setBigDecimal(2, new BigDecimal(product.getPrice())); // Set price as BigDecimal
            statement.setString(3, product.getStorage());
            statement.setInt(4, product.getRam());
            statement.setString(5, product.getColor());
            statement.setString(6, product.getOperatingSystem());
            statement.setString(7, product.getReleaseDate());
            statement.setInt(8, product.getId()); // Set product ID for updating
    
            int rowsUpdated = statement.executeUpdate();
            return rowsUpdated > 0; // Return true if the product was successfully updated
    
        } catch (SQLException e) {
            System.out.println("Error updating product.");
            e.printStackTrace();
        }
        return false; // Return false if an error occurs
    }
    

    // DeliveryDetail class to represent delivery information
    public static class DeliveryDetail {
        private int deliveryId;
        private String trackingNumber;
        private String deliveryMethod;
        private Date expectedDeliveryDate;
        private String deliveryStatus;
        private Date dateOfSale;
        private String customerName;
        private String deliveryCity;
        private String deliveryCountry;

        public DeliveryDetail(int deliveryId, String trackingNumber, String deliveryMethod, Date expectedDeliveryDate,
                              String deliveryStatus, Date dateOfSale, String customerName, String deliveryCity, String deliveryCountry) {
            this.deliveryId = deliveryId;
            this.trackingNumber = trackingNumber;
            this.deliveryMethod = deliveryMethod;
            this.expectedDeliveryDate = expectedDeliveryDate;
            this.deliveryStatus = deliveryStatus;
            this.dateOfSale = dateOfSale;
            this.customerName = customerName;
            this.deliveryCity = deliveryCity;
            this.deliveryCountry = deliveryCountry;
        }

        // Getters
        public int getDeliveryId() {
            return deliveryId;
        }

        public String getTrackingNumber() {
            return trackingNumber;
        }

        public String getDeliveryMethod() {
            return deliveryMethod;
        }

        public Date getExpectedDeliveryDate() {
            return expectedDeliveryDate;
        }

        public String getDeliveryStatus() {
            return deliveryStatus;
        }

        public Date getDateOfSale() {
            return dateOfSale;
        }

        public String getCustomerName() {
            return customerName;
        }

        public String getDeliveryCity() {
            return deliveryCity;
        }

        public String getDeliveryCountry() {
            return deliveryCountry;
        }
    }

    // Get delivery details
    public static List<DeliveryDetail> getDeliveryDetails() {
        List<DeliveryDetail> deliveryDetails = new ArrayList<>();
        String query = "SELECT delivery_id, tracking_number, delivery_method, expected_delivery_date, delivery_status, " +
                "date_of_sale, customer_name, delivery_city, delivery_country FROM view_DeliveryDetails";

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                DeliveryDetail detail = new DeliveryDetail(
                        resultSet.getInt("delivery_id"),
                        resultSet.getString("tracking_number"),
                        resultSet.getString("delivery_method"),
                        resultSet.getDate("expected_delivery_date"),
                        resultSet.getString("delivery_status"),
                        resultSet.getDate("date_of_sale"),
                        resultSet.getString("customer_name"),
                        resultSet.getString("delivery_city"),
                        resultSet.getString("delivery_country")
                );
                deliveryDetails.add(detail);
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving delivery details.");
            e.printStackTrace();
        }

        return deliveryDetails;
    }

    // InventoryDetail class to represent inventory information
    public static class InventoryDetail {
        private int inventoryId;
        private String smartphoneModel;
        private String storage;
        private int ram;
        private String color;
        private BigDecimal smartphonePrice;
        private int availableStock;

        public InventoryDetail(int inventoryId, String smartphoneModel, String storage, int ram, String color,
                               BigDecimal smartphonePrice, int availableStock) {
            this.inventoryId = inventoryId;
            this.smartphoneModel = smartphoneModel;
            this.storage = storage;
            this.ram = ram;
            this.color = color;
            this.smartphonePrice = smartphonePrice;
            this.availableStock = availableStock;
        }

        // Getters
        public int getInventoryId() {
            return inventoryId;
        }

        public String getSmartphoneModel() {
            return smartphoneModel;
        }

        public String getStorage() {
            return storage;
        }

        public int getRam() {
            return ram;
        }

        public String getColor() {
            return color;
        }

        public BigDecimal getSmartphonePrice() {
            return smartphonePrice;
        }

        public int getAvailableStock() {
            return availableStock;
        }
    }

    // Get inventory details
    public static List<InventoryDetail> getInventoryDetails() {
        List<InventoryDetail> inventoryDetails = new ArrayList<>();
        String query = "SELECT inventory_id, smartphone_model, storage, ram, color, smartphone_price, available_stock FROM View_InventoryDetails";
    
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery()) {
    
            while (resultSet.next()) {
                InventoryDetail detail = new InventoryDetail(
                        resultSet.getInt("inventory_id"),
                        resultSet.getString("smartphone_model"),
                        resultSet.getString("storage"),
                        resultSet.getInt("ram"),
                        resultSet.getString("color"),
                        resultSet.getBigDecimal("smartphone_price"), // Ensure this matches the view's column name
                        resultSet.getInt("available_stock")
                );
                inventoryDetails.add(detail);
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving inventory details.");
            e.printStackTrace();
        }
    
        return inventoryDetails;
    }
    
}
