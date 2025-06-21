import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.color.*;
import java.awt.font.*;

public class addplant {
    void add(){
    JFrame f=new JFrame("Add New Plant");
    f.setBounds(100, 100, 600, 400);
    f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    f.setLayout(null);
    f.getContentPane().setBackground(Color.black);
    
    JLabel name= new JLabel("Plant Name:");
    name.setBounds(100, 60, 100, 25);
    name.setForeground(Color.white);  
    name.setBackground(Color.black);
    name.setFont(new Font ("georgia", Font.BOLD, 15));
    f.add(name);

    JTextField nameField = new JTextField();
    nameField.setBounds(200, 60, 200, 25);
    nameField.setBackground(Color.white);
    f.add(nameField);

    JLabel type= new JLabel("Type:");
    //dropdown menu for different types of of areas where plants can be kept
    type.setBounds(100, 100, 100, 25);
    type.setForeground(Color.white); 
    type.setBackground(Color.black);
    type.setFont(new Font ("georgia", Font.BOLD, 15));
    f.add(type);
    String[] types = {"Indoor", "Outdoor", "Terrace", "Balcony", "Garden"};
    JComboBox<String> typeComboBox = new JComboBox<>(types);
    typeComboBox.setBounds(200, 100, 200, 25);
    typeComboBox.setBackground(Color.white);
    f.add(typeComboBox);

    JLabel Dateplanted= new JLabel("Date Planted:");
    Dateplanted.setBounds(100, 140, 200, 25);
    //date picker for date
    Dateplanted.setForeground(Color.white);
    Dateplanted.setBackground(Color.black);
    Dateplanted.setFont(new Font ("georgia", Font.BOLD, 15));
    f.add(Dateplanted);
    JTextField dateField = new JTextField();
    dateField.setBounds(300, 140, 100, 25);
    dateField.setForeground(Color.black);
    dateField.setBackground(Color.white);
    f.add(dateField);

    JLabel mintemp= new JLabel("Ideal Temperature(Min C): ");
    mintemp.setBounds(100, 180, 200, 25);
    mintemp.setForeground(Color.white);  
    mintemp.setBackground(Color.black);
    mintemp.setFont(new Font ("georgia", Font.BOLD, 15));
    f.add(mintemp);

    JTextField mintempField = new JTextField();
    mintempField.setBounds(300, 180, 100, 25);
    mintempField.setForeground(Color.black);
    mintempField.setBackground(Color.white);
    f.add(mintempField);

    JLabel maxtemp= new JLabel("Ideal Temp(Max C): ");
    maxtemp.setBounds(100, 220, 200, 25);
    maxtemp.setForeground(Color.white);  
    maxtemp.setBackground(Color.black);
    maxtemp.setFont(new Font ("georgia", Font.BOLD, 15));
    f.add(maxtemp);

    JTextField maxtempField = new JTextField();
    maxtempField.setBounds(300, 220, 100, 25);
    maxtempField.setForeground(Color.black);
    maxtempField.setBackground(Color.white);
    f.add(maxtempField);

    JButton save= new JButton("Save");
    save.setForeground(Color.white);
    save.setBackground(Color.green);
    save.setBounds(200, 280, 100, 30);  
    f.add(save);

    save.addActionListener(e->{
        String plantName = nameField.getText();
            String plantType = (String) typeComboBox.getSelectedItem();
            int minTemp = Integer.parseInt(mintempField.getText());
            int maxTemp = Integer.parseInt(maxtempField.getText());
            String newdate = dateField.getText();
            if (plantName.isEmpty() || plantType.isEmpty() || dateField.getText().isEmpty()) {
                JOptionPane.showMessageDialog(f, "Please fill in all fields", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            DataBase d = new DataBase();
            d.insertPlant(plantName, plantType, minTemp, maxTemp, newdate);
    });
    
    f.setVisible(true);
    }


    void delete() {
        JFrame f = new JFrame("Delete Plant");
        f.setBounds(500, 100, 400, 200);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(null);
        f.getContentPane().setBackground(Color.black);

        JLabel nameLabel = new JLabel("Enter Plant name:");
        nameLabel.setBounds(50, 50, 150, 25);
        nameLabel.setForeground(Color.white);
        nameLabel.setFont(new Font("Georgia", Font.BOLD, 15));
        f.add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(200, 50, 100, 25);
        nameField.setBackground(Color.white);
        f.add(nameField);

        JButton deleteButton = new JButton("Delete");
        deleteButton.setBounds(140, 100, 100, 30);
        deleteButton.setBackground(Color.green);
        deleteButton.setForeground(Color.white);
        f.add(deleteButton);

        deleteButton.addActionListener(e -> {
                DataBase d = new DataBase();
                d.deletePlant(nameField.getText());  // You must implement this method in your DataBase class
                JOptionPane.showMessageDialog(f, "Plant deleted successfully");
        });

        f.setVisible(true);
    }
    
    void update() {
        JFrame f = new JFrame("Update Plant");
        f.setBounds(1000, 100, 600, 400);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(null);
        f.getContentPane().setBackground(Color.black);


        JLabel name = new JLabel("Old Name:");
        name.setBounds(100, 60, 150, 25);
        name.setForeground(Color.white);
        name.setFont(new Font("Georgia", Font.BOLD, 15));
        f.add(name);

        JTextField nameField = new JTextField();
        nameField.setBounds(300, 60, 150, 25);
        f.add(nameField);

        JLabel type = new JLabel("New Type:");
        type.setBounds(100, 100, 150, 25);
        type.setForeground(Color.white);
        type.setFont(new Font("Georgia", Font.BOLD, 15));
        f.add(type);

        String[] types = {"Indoor", "Outdoor", "Terrace", "Balcony", "Garden"};
        JComboBox<String> typeBox = new JComboBox<>(types);
        typeBox.setBounds(300, 100, 150, 25);
        f.add(typeBox);

        JLabel minTempLabel = new JLabel("New Min Temp:");
        minTempLabel.setBounds(100, 140, 150, 25);
        minTempLabel.setForeground(Color.white);
        minTempLabel.setFont(new Font("Georgia", Font.BOLD, 15));
        f.add(minTempLabel);

        JTextField minTempField = new JTextField();
        minTempField.setBounds(300, 140, 150, 25);
        f.add(minTempField);

        JLabel maxTempLabel = new JLabel("New Max Temp:");
        maxTempLabel.setBounds(100, 180, 150, 25);
        maxTempLabel.setForeground(Color.white);
        maxTempLabel.setFont(new Font("Georgia", Font.BOLD, 15));
        f.add(maxTempLabel);

        JTextField maxTempField = new JTextField();
        maxTempField.setBounds(300, 180, 150, 25);
        f.add(maxTempField);

        JLabel dateLabel = new JLabel("New Date:");
        dateLabel.setBounds(100, 220, 150, 25);
        dateLabel.setForeground(Color.white);
        dateLabel.setFont(new Font("Georgia", Font.BOLD, 15));
        f.add(dateLabel);

        JTextField dateField = new JTextField();
        dateField.setBounds(300, 220, 150, 25);
        f.add(dateField);

        JButton updateBtn = new JButton("Update");
        updateBtn.setBounds(220, 280, 100, 30);
        updateBtn.setBackground(Color.green);
        updateBtn.setForeground(Color.black);
        f.add(updateBtn);

        updateBtn.addActionListener(e -> {
            try {
                String nameVal = nameField.getText();
                String typeVal = (String) typeBox.getSelectedItem();
                int minTemp = Integer.parseInt(minTempField.getText());
                int maxTemp = Integer.parseInt(maxTempField.getText());
                String date = dateField.getText();

                if (nameVal.isEmpty() || date.isEmpty()) {
                    JOptionPane.showMessageDialog(f, "Please fill all fields", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                DataBase d = new DataBase();
                d.updatePlant(nameVal, date, minTemp, maxTemp, date); // Implement this method
                JOptionPane.showMessageDialog(f, "Plant updated successfully");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(f, "Please enter valid numbers", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        f.setVisible(true);
    }
}