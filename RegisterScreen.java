import javax.swing.*;
import java.awt.*;
import java.io.IOException;

public class RegisterScreen extends JFrame {
    private JTextField userField;
    private JPasswordField passField;

    public RegisterScreen() {
        setTitle("Register");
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

        JButton registerBtn = new JButton("Register");
        JButton backBtn = new JButton("Back");
        panel.add(registerBtn);
        panel.add(backBtn);

        add(panel);

        registerBtn.addActionListener(e -> doRegister());
        backBtn.addActionListener(e -> {
            dispose();
            new LoginScreen();
        });

        setVisible(true);
    }

    private void doRegister() {
        String username = userField.getText();
        String password = new String(passField.getPassword());
        try {
            if (DataHandler.register(username, password)) {
                JOptionPane.showMessageDialog(this, "Registration successful! Login now.");
                dispose();
                new LoginScreen();
            } else {
                JOptionPane.showMessageDialog(this, "Username already exists!");
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
