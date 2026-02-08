import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegisterPage {

    public static void showRegisterPage() {
        // Create the main frame
        JFrame frame = new JFrame("Register");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create components
        JLabel firstNameLabel = new JLabel("First Name:");
        JLabel lastNameLabel = new JLabel("Last Name:");
        JLabel emailLabel = new JLabel("Email:");
        JLabel countryLabel = new JLabel("Country:");
        JLabel cityLabel = new JLabel("City:");
        JLabel zipcodeLabel = new JLabel("Zip Code:");
        JLabel usernameLabel = new JLabel("Username:");
        JLabel passwordLabel = new JLabel("Password:");
        JTextField firstNameField = new JTextField(20);
        JTextField lastNameField = new JTextField(20);
        JTextField emailField = new JTextField(20);
        JTextField countryField = new JTextField(20);
        JTextField cityField = new JTextField(20);
        JTextField zipcodeField = new JTextField(10);
        JTextField usernameField = new JTextField(20);
        JPasswordField passwordField = new JPasswordField(20);
        JButton registerButton = new JButton("Register");
        JButton backButton = new JButton("Back");

        // Layout
        JPanel panel = new JPanel(new GridLayout(10, 2, 10, 10));
        panel.add(firstNameLabel);
        panel.add(firstNameField);
        panel.add(lastNameLabel);
        panel.add(lastNameField);
        panel.add(emailLabel);
        panel.add(emailField);
        panel.add(countryLabel);
        panel.add(countryField);
        panel.add(cityLabel);
        panel.add(cityField);
        panel.add(zipcodeLabel);
        panel.add(zipcodeField);
        panel.add(usernameLabel);
        panel.add(usernameField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(registerButton);
        panel.add(backButton);

        frame.add(panel);
        frame.setVisible(true);

        // Register Action Listener
        registerButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String firstName = firstNameField.getText();
                String lastName = lastNameField.getText();
                String email = emailField.getText();
                String country = countryField.getText();
                String city = cityField.getText();
                String zipcode = zipcodeField.getText();
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());

                // Save customer to the database
                if (DatabaseConnector.addCustomer(firstName, lastName, email, country, city, zipcode, username, password)) {
                    JOptionPane.showMessageDialog(frame, "Registration successful!");
                    frame.dispose();
                    LoginPage.showLoginPage(); // Go back to the login page
                } else {
                    JOptionPane.showMessageDialog(frame, "Registration failed! Username or email might already exist.");
                }
            }
        });

        // Back Action Listener
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                LoginPage.showLoginPage(); // Go back to the login page
            }
        });
    }
    public static void main(String[] args) {
        showRegisterPage();
    }
}
