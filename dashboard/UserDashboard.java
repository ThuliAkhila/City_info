package dashboard;

import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;
import modules.*;

public class UserDashboard extends JFrame {
    private String username;
    private JComboBox<String> cityCombo;
    private JLabel cityImageLabel;
    private JLabel cityDetailsLabel;
    private Map<String, CityInfo> cityInfoMap = new HashMap<>();

    private ImageIcon currentImageIcon; // store original image for scaling

    public UserDashboard(String username) {
        this.username = username;
        setTitle("User Dashboard - " + username);
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Populate city data
        populateCityInfo();

        // Title
        JLabel title = new JLabel("Welcome, " + username + "!", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));

        // City Selection
        JLabel cityLabel = new JLabel("Select City:");
        String[] cities = {"Hyderabad", "Mumbai", "Delhi", "Bangalore", "Chennai"};
        cityCombo = new JComboBox<>(cities);

        // City image and details
        cityImageLabel = new JLabel();
        cityImageLabel.setHorizontalAlignment(SwingConstants.CENTER);

        cityDetailsLabel = new JLabel();
        cityDetailsLabel.setVerticalAlignment(SwingConstants.TOP);
        cityDetailsLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JScrollPane detailsScroll = new JScrollPane(cityDetailsLabel);
        detailsScroll.setPreferredSize(new Dimension(800, 150));

        // Panels
        JPanel topPanel = new JPanel(new FlowLayout());
        topPanel.add(cityLabel);
        topPanel.add(cityCombo);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(cityImageLabel, BorderLayout.CENTER);
        centerPanel.add(detailsScroll, BorderLayout.SOUTH);

        JPanel buttonPanel = new JPanel(new GridLayout(3, 2, 15, 15));
        JButton btnHotels = new JButton("View Hotels");
        JButton btnHospitals = new JButton("View Hospitals");
        JButton btnHostels = new JButton("View Hostels");
        JButton btnEducation = new JButton("View Education");
        JButton btnRestaurants = new JButton("View Restaurants");
        JButton btnATMs = new JButton("View ATMs");

        buttonPanel.add(btnHotels);
        buttonPanel.add(btnHospitals);
        buttonPanel.add(btnHostels);
        buttonPanel.add(btnEducation);
        buttonPanel.add(btnRestaurants);
        buttonPanel.add(btnATMs);

        // Module button listeners
        btnHotels.addActionListener(e -> new HotelsViewer(getSelectedCity()));
        btnHospitals.addActionListener(e -> new HospitalsViewer(getSelectedCity()));
        btnHostels.addActionListener(e -> new HostelsViewer(getSelectedCity()));
        btnEducation.addActionListener(e -> new EducationViewer(getSelectedCity()));
        btnRestaurants.addActionListener(e -> new RestaurantsViewer(getSelectedCity()));
        btnATMs.addActionListener(e -> new ATMsViewer(getSelectedCity()));

        // City selection listener
        cityCombo.addActionListener(e -> updateCityDisplay(getSelectedCity()));

        // Resize listener to scale image dynamically
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                scaleImageToLabel();
            }
        });

        // Main Layout
        setLayout(new BorderLayout(10, 10));
        add(title, BorderLayout.NORTH);
        add(topPanel, BorderLayout.SOUTH);
        add(centerPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.EAST);

        // Initialize display
        updateCityDisplay(getSelectedCity());

        setVisible(true);
    }

    private void populateCityInfo() {
        cityInfoMap.put("Hyderabad", new CityInfo("images/hyderabad.jpg",
                "Hyderabad is famous for Charminar, Pearls, and Biryani. History: Founded in 1591 by Muhammad Quli Qutb Shah."));
        cityInfoMap.put("Mumbai", new CityInfo("images/mumbai.jpg",
                "Mumbai is the financial capital of India and famous for Bollywood and Gateway of India. History: Developed as a port city under British rule."));
        cityInfoMap.put("Delhi", new CityInfo("images/delhi.jpg",
                "Delhi, the capital of India, has India Gate, Red Fort, and Lotus Temple. History: Capital of many empires including Mughals."));
        cityInfoMap.put("Bangalore", new CityInfo("images/bangalore.jpg",
                "Bangalore is famous as the Silicon Valley of India and for gardens. History: Founded in 1537 by Kempe Gowda."));
        cityInfoMap.put("Chennai", new CityInfo("images/chennai.jpg",
                "Chennai is known for Marina Beach, temples, and South Indian cuisine. History: Established as Madras by the British in 1639."));
    }

    private void updateCityDisplay(String city) {
        CityInfo info = cityInfoMap.get(city);
        if (info != null) {
            currentImageIcon = new ImageIcon(info.imagePath); // store original image
            scaleImageToLabel();

            // Use HTML to color city details text in blue
            String htmlText = "<html><body style='color: blue; padding:5px;'>"
                    + "<b>" + city + ":</b> " + info.details
                    + "</body></html>";
            cityDetailsLabel.setText(htmlText);
        }
    }

    private void scaleImageToLabel() {
        if (currentImageIcon != null) {
            int labelWidth = cityImageLabel.getWidth();
            int labelHeight = cityImageLabel.getHeight();
            if (labelWidth > 0 && labelHeight > 0) {
                Image scaledImg = currentImageIcon.getImage().getScaledInstance(labelWidth, labelHeight, Image.SCALE_SMOOTH);
                cityImageLabel.setIcon(new ImageIcon(scaledImg));
            }
        }
    }

    private String getSelectedCity() {
        return (String) cityCombo.getSelectedItem();
    }

    private static class CityInfo {
        String imagePath;
        String details;

        CityInfo(String imagePath, String details) {
            this.imagePath = imagePath;
            this.details = details;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new UserDashboard("TestUser"));
    }
}
