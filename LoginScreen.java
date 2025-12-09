import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

public class LoginScreen extends JFrame {
    private JTextField userField;
    private JPasswordField passField;

    public LoginScreen() {
        setTitle("Login");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.add(new JLabel("Username:"));
        userField = new JTextField();
        panel.add(userField);

        panel.add(new JLabel("Password:"));
        passField = new JPasswordField();
        panel.add(passField);

        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register");
        panel.add(loginBtn);
        panel.add(registerBtn);

        add(panel);

        // Use lambda to avoid unused import warnings
        loginBtn.addActionListener(e -> doLogin());
        registerBtn.addActionListener(e -> {
            dispose();
            new RegisterScreen();
        });

        setVisible(true);
    }

    private void doLogin() {
        String username = userField.getText();
        String password = new String(passField.getPassword());
        try {
            if (DataHandler.login(username, password)) {
                JOptionPane.showMessageDialog(this, "Login successful!");
                dispose();
                new TestScreen(username);
            } else {
                JOptionPane.showMessageDialog(this, "Login failed! Invalid credentials.");
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
