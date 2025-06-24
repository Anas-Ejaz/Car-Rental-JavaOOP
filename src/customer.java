import java.awt.*;
import javax.swing.*;

public class customer {
    void customerPortal(){
        
          JFrame a= new JFrame("Posh Rental System");
        a.setBounds(400, 120, 800, 500);
        a.setBackground(Color.BLACK);
        a.setLayout(null);

        ImageIcon backgroundImg = new ImageIcon("src\\carbg.jpg");
        JLabel background = new JLabel(backgroundImg);
        background.setBounds(400, 120, 800, 500);
        a.setContentPane(background);

        JLabel posh= new JLabel("POSH");
        posh.setBounds(20, 0, 250 , 50);
        posh.setFont(new Font("georgia", Font.BOLD, 30));
        posh.setForeground(Color.white);
        a.add(posh);
        JSeparator sep= new JSeparator();
        sep.setBounds(21, 40, 96, 10); 
        sep.setForeground(Color.yellow);
        a.add(sep);

        JLabel car= new JLabel("Car Rental Management System");
        car.setBounds(20, 35, 350, 50);
        car.setFont(new Font ("georgia", Font.PLAIN, 15));
        car.setForeground(Color.white);
        a.add(car);
        a.setVisible(true);
        database db=new database();
        String data = db.viewcars();
        
        JTextArea displayArea = new JTextArea(30, 70);
        displayArea.setEditable(false);
        displayArea.setFont(new Font("georgia", Font.PLAIN, 16));
        displayArea.setText(data);

        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBounds(60, 90, 600, 300);
        a.add(scrollPane); 

        JLabel ID = new JLabel("ID:");
        ID.setBounds(100, 90, 100, 30);
        ID.setForeground(Color.white);
        a.add(ID);
        JTextField IDField = new JTextField();
        IDField.setBounds(200, 90, 150, 30); 
        a.add(IDField);

    }
}
