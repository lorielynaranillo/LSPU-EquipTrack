package views;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    private final Color ORANGE = new Color(232, 117, 50);
    private final Color NAVY = new Color(23, 43, 77);
    private final Color BACKGROUND = new Color(244, 246, 248);

    public LoginFrame() {

        setTitle("LSPU EquipTrack - Login");
        setSize(900, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridLayout(1, 2));
        mainPanel.setBackground(BACKGROUND);

        // LEFT PANEL
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(NAVY);
        leftPanel.setLayout(new GridBagLayout());

        JLabel logo = new JLabel("LSPU EQUIPTRACK");
        logo.setFont(new Font("Arial", Font.BOLD, 32));
        logo.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("LSPU SPCC EQUIPMENT BORROWING MANAGEMENT SYSTEM");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(Color.WHITE);

        JPanel branding = new JPanel();
        branding.setOpaque(false);
        branding.setLayout(new BoxLayout(branding, BoxLayout.Y_AXIS));

        logo.setAlignmentX(Component.CENTER_ALIGNMENT);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        branding.add(logo);
        branding.add(Box.createVerticalStrut(12));
        branding.add(subtitle);

        leftPanel.add(branding);

        // RIGHT PANEL
        JPanel rightPanel = new JPanel();
        rightPanel.setBackground(BACKGROUND);
        rightPanel.setLayout(null);

        JLabel welcome = new JLabel("Welcome Back!");
        welcome.setFont(new Font("Arial", Font.BOLD, 30));
        welcome.setForeground(NAVY);
        welcome.setBounds(65, 80, 350, 45);

        JLabel instruction = new JLabel(
            "Sign in to access your account"
        );
        instruction.setFont(new Font("Arial", Font.PLAIN, 14));
        instruction.setForeground(Color.GRAY);
        instruction.setBounds(68, 125, 300, 25);

        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setBounds(70, 185, 250, 25);

        usernameField = new JTextField();
        usernameField.setBounds(70, 215, 330, 42);

        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setBounds(70, 275, 250, 25);

        passwordField = new JPasswordField();
        passwordField.setBounds(70, 305, 330, 42);

        JButton loginButton = new JButton("SIGN IN");
        loginButton.setBounds(70, 375, 330, 45);
        loginButton.setBackground(ORANGE);
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        loginButton.setFocusPainted(false);
        loginButton.setBorderPainted(false);
        loginButton.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        loginButton.addActionListener(e -> login());

        // ENTER KEY SUPPORT
        passwordField.addActionListener(e -> login());

        JLabel footer = new JLabel("LSPU EquipTrack © 2026");
        footer.setFont(new Font("Arial", Font.PLAIN, 11));
        footer.setForeground(Color.GRAY);
        footer.setBounds(70, 465, 300, 20);

        rightPanel.add(welcome);
        rightPanel.add(instruction);
        rightPanel.add(usernameLabel);
        rightPanel.add(usernameField);
        rightPanel.add(passwordLabel);
        rightPanel.add(passwordField);
        rightPanel.add(loginButton);
        rightPanel.add(footer);

        mainPanel.add(leftPanel);
        mainPanel.add(rightPanel);

        add(mainPanel);
    }

    // LOGIN METHOD
    private void login() {

        String username = usernameField.getText().trim();
        String password = new String(
            passwordField.getPassword()
        );

        if (username.equals("lspuspccequiptrack@gmail.com")
                && password.equals("equiptracksystem")) {

            JOptionPane.showMessageDialog(
                this,
                "Login successful!",
                "Welcome",
                JOptionPane.INFORMATION_MESSAGE
            );

            DashboardFrame dashboard = new DashboardFrame();
            dashboard.setVisible(true);

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                this,
                "Invalid username or password.",
                "Login Failed",
                JOptionPane.ERROR_MESSAGE
            );

            passwordField.setText("");
            passwordField.requestFocus();
        }
    }
}