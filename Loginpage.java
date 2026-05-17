import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Loginpage extends JFrame {

    JTextField usernameField;
    JPasswordField passwordField;

    public Loginpage() {

        setTitle("Student Grade Tracker - Login");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main Panel
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(20, 25, 45));

        // Title
        JLabel title = new JLabel("Student Grade Tracker");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBounds(90, 20, 300, 30);
        panel.add(title);

        // Username Label
        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Arial", Font.BOLD, 16));
        userLabel.setBounds(50, 80, 100, 25);
        panel.add(userLabel);
        title.setForeground(Color.WHITE);
        userLabel.setForeground(Color.WHITE);
    

        // Username Field 
        usernameField = new JTextField();
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14));
        usernameField.setBounds(160, 80, 180, 30);
        panel.add(usernameField);
        usernameField.setBorder(
        BorderFactory.createLineBorder(
                new Color(0,120,215),2));

        // Password Label
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Arial", Font.BOLD, 16));
        passLabel.setBounds(50, 130, 100, 25);
        panel.add(passLabel);

        // Password Field
        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordField.setBounds(160, 130, 180, 30);
        passwordField.setForeground(Color.WHITE);
        passwordField.setCaretColor(Color.WHITE);
        passwordField.setBackground(new Color(30,30,45));
        passwordField.setBorder(
            BorderFactory.createLineBorder(
                new Color(0,120,215),2));
        panel.add(passwordField);

        // Login Button
        JButton loginButton = new JButton("Login");
        

           loginButton.setBounds(160, 190, 140, 40);

          loginButton.setBackground(new Color(0, 120, 215));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Arial", Font.BOLD, 15));
        panel.add(loginButton);
        loginButton.addMouseListener(new java.awt.event.MouseAdapter() {

    public void mouseEntered(java.awt.event.MouseEvent evt) {

        loginButton.setBackground(
                new Color(0, 150, 255));
    }

    public void mouseExited(java.awt.event.MouseEvent evt) {

        loginButton.setBackground(
                new Color(0, 120, 215));
    }
});

        // Login Action
        loginButton.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());

                // Default Login
                if (username.equals("admin") &&
                        password.equals("1234")) {

                    JOptionPane.showMessageDialog(null,
                            "Login Successful!");

                    dispose();

                    // Open Main Application
                    new StudentGradeTrackerGUI();

                } else {

                    JOptionPane.showMessageDialog(null,
                            "Invalid Username or Password!");
                }
            }
        });

        add(panel);
        setVisible(true);
    }

    public static void main(String[] args) {

        new Loginpage();
    }
}
