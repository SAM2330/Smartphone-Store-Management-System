import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginPage {

    public static void showLoginPage() {
        // Create the main frame
        JFrame frame = new JFrame("Login");
        frame.setSize(400, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create components
        JLabel usernameLabel = new JLabel("Username:");
        JLabel passwordLabel = new JLabel("Password:");
        JTextField usernameField = new JTextField(20);
        JPasswordField passwordField = new JPasswordField(20);
        JButton loginButton = new JButton("Login");
        JButton registerButton = new JButton("Register");

        // Layout
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.add(usernameLabel);
        panel.add(usernameField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(new JLabel()); 
        panel.add(loginButton);
        panel.add(new JLabel()); 
        panel.add(registerButton);

        frame.add(panel);
        frame.setVisible(true);

        // Login Action Listener
        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());

                // Validate login
                if (DatabaseConnector.validateUser(username, password)) {
                    JOptionPane.showMessageDialog(frame, "Login successful");

                    // Check user role
                    if (DatabaseConnector.getUserRole(username).equals("admin")) {
                        AdminPage.showAdminPage(); 
                    } else {
                        UserPage.showUserPage(); 
                    }
                    frame.dispose();
                } else {
                    JOptionPane.showMessageDialog(frame, "Invalid credentials");
                }
            }
        });

        // Register Action Listener
        registerButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                RegisterPage.showRegisterPage(); 
            }
        });
    }

    public static void main(String[] args) {
        showLoginPage();
    }
}
