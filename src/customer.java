import java.awt.*;
import javax.swing.*;

public class customer {
    public String username, password;

    customer(String username, String password) {
        this.username = username;
        this.password = password;
    }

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

        JLabel welcome = new JLabel("Welcome " + username);
        welcome.setBounds(500, 40, 300, 30);
        welcome.setFont(new Font("georgia", Font.BOLD, 20));
        welcome.setForeground(Color.white);
        a.add(welcome);

        database db=new database();
        String data = db.viewcars();

        if (data == null || data.isEmpty()) {
            data = "No cars available.";
        }
        
        JTextArea displayArea = new JTextArea(30, 70);
        displayArea.setEditable(false);
        displayArea.setFont(new Font("georgia", Font.PLAIN, 16));
        displayArea.setText(data);

        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBounds(50, 90, 350, 250);
        a.add(scrollPane); 

        JLabel PlateNo = new JLabel("PlateNo:");
        PlateNo.setBounds(450, 90, 100, 30);
        PlateNo.setForeground(Color.white);
        a.add(PlateNo);
        JTextField PlateNoField = new JTextField();
        PlateNoField.setBounds(510, 90, 150, 30); 
        a.add(PlateNoField);

        JLabel hours = new JLabel("Hours:");
        hours.setBounds(450, 140, 100, 30);
        hours.setForeground(Color.white);
        a.add(hours);
        JTextField hoursField = new JTextField();
        hoursField.setBounds(510, 140, 150, 30);
        a.add(hoursField);
        JButton rentButton = new JButton("Rent");
        rentButton.setBounds(620, 350, 110, 30);
        rentButton.setBackground(Color.green);
        rentButton.setForeground(Color.white);
        a.add(rentButton);
        rentButton.addActionListener(e -> {
            String carPlateNo = PlateNoField.getText();
            if (carPlateNo.isEmpty()) {
                JOptionPane.showMessageDialog(a, "Please enter a valid PlateNo.");
                return;
            }

            int renthours;
            try {
                renthours = Integer.parseInt(hoursField.getText());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(a, "Please enter a valid number for Rent Hours.");
                return;
            }

            if(renthours <= 0) {
                JOptionPane.showMessageDialog(a, "Please enter a valid number for Rent Hours.");
                return;
            }

            if(db.returnCar(carPlateNo)){
                billing(carPlateNo,renthours);
                a.dispose();
            } else {
                JOptionPane.showMessageDialog(a, "Car not found");
            }

        });

       JButton back=new JButton("Return");
        back.setBounds(620,400, 110, 30);
        back.setForeground(Color.white);
        back.setBackground(Color.green);
        a.add(back);
        back.addActionListener(e->{
            a.dispose();
            login l = new login();
            l.loginPage();
        });

    }

    void billing(String carPlateNo, int renthours){
        JFrame a= new JFrame("View Cars");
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
        String data = db.bill(username, password, carPlateNo, renthours);
        
        JTextArea displayArea = new JTextArea(30, 70);
        displayArea.setEditable(false);
        displayArea.setFont(new Font("georgia", Font.PLAIN, 16));
        displayArea.setText(data);

        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBounds(60, 90, 600, 300);
        a.add(scrollPane);  

        JButton confirmButton = new JButton("Confirm");
        confirmButton.setBounds(480,400, 110, 30);
        confirmButton.setForeground(Color.white);
        confirmButton.setBackground(Color.green);
        a.add(confirmButton);
        confirmButton.addActionListener(e->{

            String exceptionStr = db.addtransaction(data);

            JOptionPane.showMessageDialog(a, exceptionStr);
            customerPortal();
            a.dispose();
        });

        JButton back=new JButton("Cancel");
        back.setBounds(620,400, 110, 30);
        back.setForeground(Color.white);
        back.setBackground(Color.green);
        a.add(back);
        back.addActionListener(e->{
            JOptionPane.showMessageDialog(a, "Order Cancelled");
            customerPortal();
            a.dispose();
        });
    }
}
