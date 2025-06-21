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
    name.setBounds(100, 100, 100, 25);
    name.setForeground(Color.white);  
    name.setBackground(Color.black);
    name.setFont(new Font ("georgia", Font.BOLD, 15));
    f.add(name);

    JTextField nameField = new JTextField();
    nameField.setBounds(200, 100, 200, 25);
    nameField.setBackground(Color.white);
    f.add(nameField);

    JLabel type= new JLabel("Type:");
    //dropdown menu for different types of of areas where plants can be kept
    type.setBounds(100, 140, 100, 25);
    type.setForeground(Color.white); 
    type.setBackground(Color.black);
    type.setFont(new Font ("georgia", Font.BOLD, 15));
    f.add(type);
    String[] types = {"Indoor", "Outdoor", "Terrace", "Balcony", "Garden"};
    JComboBox<String> typeComboBox = new JComboBox<>(types);
    typeComboBox.setBounds(200, 140, 200, 25);
    typeComboBox.setBackground(Color.white);
    f.add(typeComboBox);

    JLabel Dateplanted= new JLabel("Date Planted:");
    Dateplanted.setBounds(100, 160, 200, 25);
    //date picker for date
    Dateplanted.setForeground(Color.white);
    Dateplanted.setBackground(Color.black);
    Dateplanted.setFont(new Font ("georgia", Font.BOLD, 15));
    f.add(Dateplanted);
    JTextField dateField = new JTextField();
    dateField.setBounds(300, 160, 100, 25);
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
    save.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            String plantName = nameField.getText();
            String plantType = (String) typeComboBox.getSelectedItem();
            String minTemp = mintempField.getText();
            String maxTemp = maxtempField.getText();
            if (plantName.isEmpty() || plantType.isEmpty() || minTemp.isEmpty() || maxTemp.isEmpty() || dateField.getText().isEmpty()) {
                JOptionPane.showMessageDialog(f, "Please fill in all fields", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            DataBase d = new DataBase();
            d.insertPlant(plantName, plantType, minTemp, maxTemp, dateField.getText());

            System.out.println("Plant details saved:");
            System.out.println("Plant Name: " + plantName);
            System.out.println("Type: " + plantType);
            System.out.println("Min Temp: " + minTemp);
            System.out.println("Max Temp: " + maxTemp);
        }
    });
    f.setVisible(true);
    f.add(save);
    JButton clear= new JButton("Clear");
    save.setForeground(Color.white);
    save.setBackground(Color.green);
    save.setBounds(200, 280, 100, 30);  
    f.add(clear);
    clear.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            nameField.setText("");
            typeComboBox.setSelectedIndex(0);
            mintempField.setText("");
            maxtempField.setText("");
        }
    });


    }
    
}
