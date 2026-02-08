import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;


public class UserPage {

   

    public static void showUserPage() {
        // Create the main frame
        JFrame frame = new JFrame("User Page - Products");
        frame.setSize(1200, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Main panel with BorderLayout
        JPanel mainPanel = new JPanel(new BorderLayout());

        // Create Navbar (top)
        JPanel navbar = createNavbar(frame);
        mainPanel.add(navbar, BorderLayout.NORTH);

        // Create the main content area (center)
        JPanel contentPanel = new JPanel(new BorderLayout());
        JPanel cardPanel = new JPanel(new GridLayout(0, 4, 10, 10)); 
        cardPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Fetch products from the backend
        List<DatabaseConnector.Product> products = DatabaseConnector.getProducts();

        // Loop through the products and create cards
        for (DatabaseConnector.Product product : products) {
            String modelName = product.getModelName();

            // Create a card panel for each product
            JPanel card = new JPanel();
            card.setLayout(new BorderLayout());
            card.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
            card.setBackground(Color.LIGHT_GRAY);

            // Product title
            JLabel title = new JLabel(modelName, JLabel.CENTER);
            title.setFont(new Font("Arial", Font.BOLD, 14));
            card.add(title, BorderLayout.NORTH);

            // Product details
            JTextArea details = new JTextArea(
                "Price: $" + product.getPrice() + "\n" +
                "Storage: " + product.getStorage() + "\n" +
                "RAM: " + product.getRam() + "GB\n" +
                "Color: " + product.getColor() + "\n" +
                "OS: " + product.getOperatingSystem() + "\n" +
                "Release Date: " + product.getReleaseDate()
            );
            details.setEditable(false);
            details.setFont(new Font("Arial", Font.PLAIN, 12));
            
            card.add(details, BorderLayout.CENTER);

            // Order button
            JButton orderButton = new JButton("Order Now");
            orderButton.addActionListener(e -> {
                addToCart(product);
                JOptionPane.showMessageDialog(frame, modelName + " added to cart!");
            });
            card.add(orderButton, BorderLayout.SOUTH);

            // Add the card to the main panel
            cardPanel.add(card);
        }

        // Add the product grid to the content panel
        JScrollPane scrollPane = new JScrollPane(cardPanel);
        contentPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        // Add the main panel to the frame
        frame.add(mainPanel);

        // Show the frame
        frame.setVisible(true);
    }

    // Add product to cart
    public static void addToCart(DatabaseConnector.Product product) {
        String modelName = product.getModelName();
        if (cart.containsKey(modelName)) {
            cart.get(modelName).incrementQuantity();
        } else {
            cart.put(modelName, new CartItem(product, 1));
        }
    }

    // Create Navbar with Login and Cart Buttons
    public static JPanel createNavbar(JFrame frame) {
        JPanel navbar = new JPanel();
        navbar.setLayout(new GridLayout(1, 5));
        navbar.setBackground(Color.DARK_GRAY);

        // Add buttons for navigation
        JButton homeButton = new JButton("Home");
        JButton cartButton = new JButton("Cart");
        JButton loginButton = new JButton("Log out");

        // Set button styles
        homeButton.setBackground(Color.LIGHT_GRAY);
        cartButton.setBackground(Color.LIGHT_GRAY);
        loginButton.setBackground(Color.LIGHT_GRAY);

        // Add Action Listener to Cart button
        cartButton.addActionListener(e -> {
            showCartPage();
        });

        // Add Action Listener to Login button
        loginButton.addActionListener(e -> {
            frame.dispose();
            LoginPage.showLoginPage();
        });

        // Add buttons to navbar
        navbar.add(homeButton);
        navbar.add(cartButton);
        navbar.add(loginButton);

        return navbar;
    }

    // Display Cart Page
    public static void showCartPage() {
        JFrame cartFrame = new JFrame("Cart");
        cartFrame.setSize(800, 600);
        cartFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel cartPanel = new JPanel(new BorderLayout());

        // Cart items area
        JPanel cartItemsPanel = new JPanel(new GridLayout(0, 1, 10, 10));
        cartItemsPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Add cart items
        for (CartItem item : cart.values()) {
            JPanel itemPanel = new JPanel(new BorderLayout());
            itemPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));

            JTextArea itemDetails = new JTextArea(
                item.getProduct().getModelName() + "\n" +
                "Price: $" + item.getProduct().getPrice() + "\n" +
                "Quantity: " + item.getQuantity() + "\n" +
                "Total: $" + (Double.parseDouble(item.getProduct().getPrice()) * item.getQuantity())
            );
            itemDetails.setEditable(false);
         
            itemDetails.setFont(new Font("Arial", Font.PLAIN, 12));
          
            

            // Remove button
            JButton removeButton = new JButton("Remove");
            removeButton.addActionListener(e -> {
                cart.remove(item.getProduct().getModelName());
                cartFrame.dispose();
                showCartPage();
            });

            itemPanel.add(itemDetails, BorderLayout.CENTER);
            itemPanel.add(removeButton, BorderLayout.EAST);

            cartItemsPanel.add(itemPanel);
        }

        JPanel bottomPanel = new JPanel(new BorderLayout());
        JButton clearCartButton = new JButton("Clear Cart");
        JLabel totalPriceLabel = new JLabel("Total: $" + calculateTotalPrice(), JLabel.CENTER);

        clearCartButton.addActionListener(e -> {
            cart.clear();
            cartFrame.dispose();
            showCartPage();
        });

        bottomPanel.add(totalPriceLabel, BorderLayout.CENTER);
        bottomPanel.add(clearCartButton, BorderLayout.EAST);

        cartPanel.add(new JScrollPane(cartItemsPanel), BorderLayout.CENTER);
        cartPanel.add(bottomPanel, BorderLayout.SOUTH);

        cartFrame.add(cartPanel);
        cartFrame.setVisible(true);
    }

    // Calculate total price of the cart
    private static Map<String, CartItem> cart = new HashMap<>(); 
    private static double calculateTotalPrice() {
        double total = 0.0;
        for (CartItem item : cart.values()) {
            total += Double.parseDouble(item.getProduct().getPrice()) * item.getQuantity();
        }
        return total;
    }
 

    // CartItem class to manage cart data
    private static class CartItem {
        private final DatabaseConnector.Product product;
        private int quantity;

        public CartItem(DatabaseConnector.Product product, int quantity) {
            this.product = product;
            this.quantity = quantity;
        }

        public DatabaseConnector.Product getProduct() {
            return product;
        }

        public int getQuantity() {
            return quantity;
        }

        public void incrementQuantity() {
            quantity++;
        }
    }
    public static void main(String[] args) {
        showUserPage();
    }
}
