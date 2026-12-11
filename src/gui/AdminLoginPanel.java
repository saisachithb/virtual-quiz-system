package gui;



import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AdminLoginPanel extends JPanel {
    private MainWindow mainWindow;

    public AdminLoginPanel(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("🔐 Admin Login", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        JTextField usernameField = new JTextField(15);
        JPasswordField passwordField = new JPasswordField(15);

        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("👤 Username:"), gbc);

        gbc.gridx = 1;
        formPanel.add(usernameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("🔑 Password:"), gbc);

        gbc.gridx = 1;
        formPanel.add(passwordField, gbc);

        JButton loginBtn = new JButton("🚀 Login");
        JButton backBtn = new JButton("⬅️ Back");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(loginBtn);
        buttonPanel.add(backBtn);

        add(title, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        loginBtn.addActionListener(e -> {
            String user = usernameField.getText().trim();
            String pass = new String(passwordField.getPassword());

            if (user.equals("admin") && pass.equals("1234")) {
                JOptionPane.showMessageDialog(this, "🎉 Welcome back, admin overlord!");
                mainWindow.showAdminDashboard();
            } else {
                JOptionPane.showMessageDialog(this, "🚫 Nope! Wrong credentials.");
            }
        });

        passwordField.addActionListener(e -> loginBtn.doClick());

        backBtn.addActionListener(e -> mainWindow.showMainMenu());
    }
}
