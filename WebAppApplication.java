import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;
import org.json.JSONObject;

public class WebAppApplication extends JFrame {
    private JTextField cityInput;
    private JButton searchButton;
    private JLabel cityLabel, tempLabel, descLabel, humidityLabel;

    public WebAppApplication() {
        setTitle("Weather Forecast Application");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel setup
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(10, 10));
        panel.setBackground(new Color(230, 240, 250));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Top panel (Search bar)
        JPanel topPanel = new JPanel(new BorderLayout(5, 5));
        cityInput = new JTextField();
        searchButton = new JButton("Search");
        searchButton.setBackground(new Color(100, 149, 237));
        searchButton.setForeground(Color.WHITE);
        searchButton.setFocusPainted(false);
        searchButton.setFont(new Font("Arial", Font.BOLD, 14));
        topPanel.add(cityInput, BorderLayout.CENTER);
        topPanel.add(searchButton, BorderLayout.EAST);

        // Center panel (Weather info)
        JPanel centerPanel = new JPanel(new GridLayout(4, 1, 5, 5));
        centerPanel.setBackground(new Color(230, 240, 250));
        cityLabel = new JLabel("City: ---", SwingConstants.CENTER);
        tempLabel = new JLabel("Temperature: --- °C", SwingConstants.CENTER);
        descLabel = new JLabel("Condition: ---", SwingConstants.CENTER);
        humidityLabel = new JLabel("Humidity: ---%", SwingConstants.CENTER);

        cityLabel.setFont(new Font("Arial", Font.BOLD, 16));
        tempLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        descLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        humidityLabel.setFont(new Font("Arial", Font.PLAIN, 14));

        centerPanel.add(cityLabel);
        centerPanel.add(tempLabel);
        centerPanel.add(descLabel);
        centerPanel.add(humidityLabel);

        // Add panels to frame
        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(centerPanel, BorderLayout.CENTER);
        add(panel);

        // Action listener
        searchButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String city = cityInput.getText().trim();
                if (!city.isEmpty()) {
                    getWeather(city);
                } else {
                    JOptionPane.showMessageDialog(null, "Please enter a city name!");
                }
            }
        });
    }

    private void getWeather(String city) {
        try {
            String apiKey = "2d7ab8e4d37e806fbf180942da13e7ae"; // Replace with your API key
            String urlStr = "https://api.openweathermap.org/data/2.5/weather?q=" 
                            + city + "&appid=" + apiKey + "&units=metric";

            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(conn.getInputStream()));
            String inputLine;
            StringBuffer response = new StringBuffer();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            JSONObject json = new JSONObject(response.toString());

            String cityName = json.getString("name");
            double temp = json.getJSONObject("main").getDouble("temp");
            int humidity = json.getJSONObject("main").getInt("humidity");
            String condition = json.getJSONArray("weather").getJSONObject(0).getString("description");

            // Update UI
            cityLabel.setText("City: " + cityName);
            tempLabel.setText("Temperature: " + temp + " °C");
            descLabel.setText("Condition: " + condition);
            humidityLabel.setText("Humidity: " + humidity + "%");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "City not found or API error!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new WebAppApplication().setVisible(true);
        });
    }
}
