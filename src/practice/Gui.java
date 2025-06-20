package practice;
import java.awt.Color;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Gui {

    void guiForm() {
        JFrame f = new JFrame("ANNS");
        f.setBounds(100, 100, 600, 400);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(null);  // Absolute positioning
        f.getContentPane().setBackground(Color.black);
        // Label for title
        JLabel titleLabel = new JLabel("Mi ANNS Application");
        titleLabel.setFont(new Font("georgia", Font.BOLD, 20));
        titleLabel.setBounds(180, 20, 300, 30);
        f.add(titleLabel);
        titleLabel.setForeground(Color.white);  // Set title color to white
        // Title underline using JSeparator

        // Underline using JSeparator
        JSeparator separator = new JSeparator();
        separator.setBounds(180, 50, 200, 2);
        f.add(separator);

        // Labels and TextFields
        JLabel intLabel = new JLabel("days 2gether?");
        intLabel.setBounds(100, 100, 100, 25);
        intLabel.setForeground(Color.white);  // Set label color to white
        f.add(intLabel);
        JTextField intField = new JTextField();
        intField.setBounds(200, 100, 200, 25);
        f.add(intField);

        JLabel strLabel1 = new JLabel("Name:");
        strLabel1.setBounds(100, 140, 100, 25);
        f.add(strLabel1);
        strLabel1.setForeground(Color.white);  // Set label color to white
        JTextField strField1 = new JTextField();
        strField1.setBounds(200, 140, 200, 25);
        f.add(strField1);

        JLabel strLabel2 = new JLabel("mine?");
        strLabel2.setBounds(100, 180, 100, 25);
        f.add(strLabel2);
        strLabel2.setForeground(Color.white);  // Set label color to white  
        JTextField strField2 = new JTextField();
        strField2.setBounds(200, 180, 200, 25);
        f.add(strField2);

        JLabel strLabel3 = new JLabel("marry me?");
        strLabel3.setBounds(100, 220, 100, 25);
        f.add(strLabel3);
        strLabel3.setForeground(Color.white);  // Set label color to white
        JTextField strField3 = new JTextField();
        strField3.setBounds(200, 220, 200, 25);
        f.add(strField3);

        // Submit Button
        JButton submitButton = new JButton("submit");
        submitButton.setBounds(250, 270, 100, 30);
        f.add(submitButton);
        submitButton.setBackground(Color.green);  // Set button color to blue
        submitButton.setForeground(Color.white);  // Set button text color to white

        // Button Action (Database logic placeholder)
        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(intField.getText());
                    String name = strField1.getText();
                    String email = strField2.getText();
                    String address = strField3.getText();

                    // Placeholder for DB insertion
                    System.out.println("ID: " + id);
                    System.out.println("Name: " + name);
                    System.out.println("Email: " + email);
                    System.out.println("Address: " + address);

                    // Add your DB code here
                    JOptionPane.showMessageDialog(f, "Data sent successfully!");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(f, "Please enter a valid integer for ID.");
                }
            }
        });

        f.setVisible(true);
    }

    public static void main(String[] args) {
        new Gui().guiForm();
    }
}

