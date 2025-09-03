package auth;

import java.awt.*;
import javax.swing.*;

public class WelcomeScreen extends JFrame {

    public WelcomeScreen() {
        setTitle("Welcome Screen");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Load background image (project_root/images/image.jpg)
        ImageIcon bgIcon = new ImageIcon("images/image.jpg");
        Image img = bgIcon.getImage();

        // Panel that paints the background image
        JPanel bgPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
            }
        };
        bgPanel.setLayout(new GridBagLayout()); // we'll center a transparent box

        // Center stack (title + buttons) on a transparent panel
        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Welcome to City Info", SwingConstants.CENTER);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setFont(new Font("Verdana", Font.BOLD, 36));
        title.setForeground(Color.BLACK);

        center.add(Box.createVerticalGlue());
        center.add(title);
        center.add(Box.createRigidArea(new Dimension(0, 24)));

        // Buttons (keep existing functionality)
        JButton loginBtn = createButton("Login", new Color(30, 144, 255));     // blue
        JButton registerBtn = createButton("Register", new Color(34, 139, 34)); // green

        // Open your existing screens; dispose welcome
        loginBtn.addActionListener(e -> { dispose(); new Login(); });
        registerBtn.addActionListener(e -> { dispose(); new Register(); });

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        btnRow.setOpaque(false);
        btnRow.add(loginBtn);
        btnRow.add(registerBtn);

        center.add(btnRow);
        center.add(Box.createVerticalGlue());

        // Place the center stack truly in the middle
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        bgPanel.add(center, gbc);

        setContentPane(bgPanel);
    }

    private JButton createButton(String text, Color bg) {
        JButton b = new JButton(text);
        b.setFont(new Font("Arial", Font.BOLD, 18));
        b.setForeground(Color.WHITE);
        b.setBackground(bg);
        b.setOpaque(true);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(10, 24, 10, 24));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new WelcomeScreen().setVisible(true));
    }
}
