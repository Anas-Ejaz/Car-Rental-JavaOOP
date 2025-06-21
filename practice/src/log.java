import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.color.*;
import java.awt.font.*;

public class log {
    
    void l(){
    JFrame f1=new JFrame("Log Maintenance Activity");
    f1.setBounds(100, 100, 600, 400);
    f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    f1.setLayout(null);
    f1.getContentPane().setBackground(Color.black);
    
    JLabel ID= new JLabel("Plant ID:");
    ID.setBounds(100, 100, 100, 25);
    ID.setForeground(Color.white);  
    ID.setBackground(Color.black);
    ID.setFont(new Font ("georgia", Font.BOLD, 15));
    f1.add(ID);

    JTextField IDField = new JTextField();
    IDField.setBounds(200, 100, 200, 25);
    IDField.setBackground(Color.white);
    f1.add(IDField);
    import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class healthrep {

    public void healthReport(String plantName) {
        JFrame f1 = new JFrame("Plant Health Report");
        f1.setBounds(100, 100, 600, 400);
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f1.setLayout(null);
        f1.getContentPane().setBackground(Color.black);

        JLabel healthReportLabel = new JLabel("Plant Health Report");
        healthReportLabel.setBounds(200, 30, 250, 30);
        healthReportLabel.setForeground(Color.white);
        healthReportLabel.setFont(new Font("georgia", Font.BOLD, 20));
        f1.add(healthReportLabel);

        JLabel nameLabel = new JLabel("Plant Name:");
        nameLabel.setBounds(100, 90, 100, 25);
        nameLabel.setForeground(Color.white);
        nameLabel.setFont(new Font("georgia", Font.BOLD, 15));
        f1.add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(220, 90, 200, 25);
        nameField.setBackground(Color.white);
        nameField.setFont(new Font("georgia", Font.PLAIN, 15));
        nameField.setEditable(false);
        f1.add(nameField);

        JLabel daysMissedLabel = new JLabel("Days Missed:");
        daysMissedLabel.setBounds(100, 130, 120, 25);
        daysMissedLabel.setForeground(Color.white);
        daysMissedLabel.setFont(new Font("georgia", Font.BOLD, 15));
        f1.add(daysMissedLabel);

        JTextField daysMissedField = new JTextField();
        daysMissedField.setBounds(220, 130, 200, 25);
        daysMissedField.setBackground(Color.white);
        daysMissedField.setFont(new Font("georgia", Font.PLAIN, 15));
        daysMissedField.setEditable(false);
        f1.add(daysMissedField);

        JLabel frequencyLabel = new JLabel("Frequency:");
        frequencyLabel.setBounds(100, 170, 100, 25);
        frequencyLabel.setForeground(Color.white);
        frequencyLabel.setFont(new Font("georgia", Font.BOLD, 15));
        f1.add(frequencyLabel);

        JTextField frequencyField = new JTextField();
        frequencyField.setBounds(220, 170, 200, 25);
        frequencyField.setBackground(Color.white);
        frequencyField.setFont(new Font("georgia", Font.PLAIN, 15));
        frequencyField.setEditable(false);
        f1.add(frequencyField);

        JLabel healthStatusLabel = new JLabel("Health Status:");
        healthStatusLabel.setBounds(100, 210, 120, 25);
        healthStatusLabel.setForeground(Color.white);
        healthStatusLabel.setFont(new Font("georgia", Font.BOLD, 15));
        f1.add(healthStatusLabel);

        JTextField healthStatusField = new JTextField();
        healthStatusField.setBounds(220, 210, 200, 25);
        healthStatusField.setBackground(Color.white);
        healthStatusField.setFont(new Font("georgia", Font.PLAIN, 15));
        healthStatusField.setEditable(false);
        f1.add(healthStatusField);

        // Fetch plant data from database
        try {
            DataBase db = new DataBase();
            Connection con = DriverManager.getConnection(db.URL, db.USERNAME, db.PASSWORD);
            String sql = "SELECT name, dateplanted, type FROM `add plants` WHERE name = ?";
            PreparedStatement prep = con.prepareStatement(sql);
            prep.setString(1, plantName);
            ResultSet rs = prep.executeQuery();

            if (rs.next()) {
                String name = rs.getString("name");
                java.sql.Date datePlanted = rs.getDate("dateplanted");
                String type = rs.getString("type");

                // Example logic for frequency and health status
                String frequency = "Every 3 days";
                if (type != null && type.toLowerCase().contains("cactus")) {
                    frequency = "Every 7 days";
                }

                // Calculate days missed (example: days since planted % frequency)
                long millis = System.currentTimeMillis();
                long daysSincePlanted = (millis - datePlanted.getTime()) / (1000 * 60 * 60 * 24);
                int freqDays = frequency.equals("Every 7 days") ? 7 : 3;
                long daysMissed = daysSincePlanted % freqDays;

                String healthStatus = daysMissed > freqDays ? "Needs Attention" : "Healthy";

                nameField.setText(name);
                daysMissedField.setText(String.valueOf(daysMissed));
                frequencyField.setText(frequency);
                healthStatusField.setText(healthStatus);
            } else {
                nameField.setText("Not found");
                daysMissedField.setText("-");
                frequencyField.setText("-");
                healthStatusField.setText("-");
            }

            rs.close();
            prep.close();
            con.close();
        } catch (Exception e) {
            nameField.setText("Error");
            daysMissedField.setText("Error");
            frequencyField.setText("Error");
            healthStatusField.setText("Error");
            e.printStackTrace();
        }

        JButton close = new JButton("Close");
        close.setBounds(220, 270, 150, 30);
        close.setBackground(Color.green);
        close.setForeground(Color.white);
        close.setFont(new Font("georgia", Font.BOLD, 15));
        close.addActionListener(e -> f1.dispose());
        f1.add(close);

        f1.setVisible(true);
    }
}
    
  
