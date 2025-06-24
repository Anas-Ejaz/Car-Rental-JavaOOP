import javax.swing.*;
// import java.awt.event.*;
import java.awt.*;
import java.awt.font.*;
public class cars {
    void car(){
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

        JButton addcars=new JButton("Add Cars");
        addcars.setBounds(60,120, 110, 30);
        addcars.setForeground(Color.white);
        addcars.setBackground(Color.green);
        a.add(addcars);
        addcars.addActionListener(e->{
            addcars();
            a.dispose();
        });

        JButton viewcars=new JButton("View Cars");
        viewcars.setBounds(60,180, 110, 30);
        viewcars.setForeground(Color.white);
        viewcars.setBackground(Color.green);
        a.add(viewcars);

        viewcars.addActionListener(e->{
            viewcars();
            a.dispose();
        });

        JButton deletecars=new JButton("Delete Cars");
        deletecars.setBounds(60,240, 110, 30);
        deletecars.setForeground(Color.white);
        deletecars.setBackground(Color.green);
        a.add(deletecars);

        deletecars.addActionListener(e->{
            deletecars();
            a.dispose();
        }); 

        JButton back=new JButton("Return");
        back.setBounds(620,400, 110, 30);
        back.setForeground(Color.white);
        back.setBackground(Color.green);
        a.add(back);
                back.addActionListener(e->{
            admin ad=new admin();
            ad.adminPortal();
            a.dispose();
        });
    
    JLabel carportal= new JLabel("Car Portal");
    carportal.setFont(new Font("georgia", Font.BOLD, 15));
    carportal.setBounds(640,35,110,30);
    carportal.setForeground(Color.white);
    carportal.setBackground(Color.green);
    a.add(carportal);
    }

    //addcar
     void addcars(){
        JFrame a= new JFrame("Add Cars");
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

        JLabel name = new JLabel("Name:");
        name.setBounds(60, 90, 100, 30);
        name.setForeground(Color.white);
        a.add(name);
        JTextField nameField = new JTextField();
        nameField.setBounds(160, 90, 150, 30); 
        a.add(nameField);

        JLabel nameplate = new JLabel("Plate No:");
        nameplate.setBounds(60, 145, 100, 30);
        nameplate.setForeground(Color.white);
        a.add(nameplate);
        JTextField nameplateField = new JTextField();
        nameplateField.setBounds(160, 145, 150, 30); 
        a.add(nameplateField);
    
        JLabel brand = new JLabel("Brand:");
        brand.setBounds(60, 200, 100, 30);
        brand.setForeground(Color.white);
        a.add(brand);
        JTextField brandField = new JTextField();
        brandField.setBounds(160, 200, 150, 30); 
        a.add(brandField);

        JLabel model= new JLabel("Model:");
        model.setBounds(60, 255, 100, 30);
        model.setForeground(Color.white);
        a.add(model);
        JTextField modelField = new JTextField();
        modelField.setBounds(160, 255, 150, 30); 
        a.add(modelField);

        JLabel engNo= new JLabel("Engine Number:");
        engNo.setBounds(60, 310, 100, 30);
        engNo.setForeground(Color.white);
        a.add(engNo);
        JTextField engNoField = new JTextField();
        engNoField.setBounds(160, 310, 150, 30); 
        a.add(engNoField);

        JLabel color = new JLabel("Color:");
        color.setBounds(60, 365, 100, 30);
        color.setForeground(Color.white);
        a.add(color);
        JTextField colorField = new JTextField();
        colorField.setBounds(160, 365, 150, 30); 
        a.add(colorField);

        JLabel rate= new JLabel("Rate(per/h):");
        rate.setBounds(60, 420, 100, 30); 
        rate.setForeground(Color.white);
        a.add(rate);
        JTextField rateField = new JTextField();
        rateField.setBounds(160, 420, 150, 30); 
        a.add(rateField);

        JButton add=new JButton("Add Car");
        add.setBounds(620 ,350, 110, 30);
        add.setForeground(Color.white);
        add.setBackground(Color.green);
        a.add(add);
        add.addActionListener(e->{
            String n1=nameField.getText();
            String n2=nameplateField.getText();
            String n3=brandField.getText();
            String n6=colorField.getText();
        
            int n4, n5, n7;

            try {
                n4 = Integer.parseInt(modelField.getText());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(a, "Please enter a valid number for Model Year.");
                return;
            }

            try {
                n5 = Integer.parseInt(engNoField.getText());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(a, "Please enter a valid number for Engine Number.");
                return;
            }

            try {
                n7 = Integer.parseInt(rateField.getText());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(a, "Please enter a valid number for Rate.");
                return;
            }


            database db=new database();
            String exceptionstr= db.addcars(n1, n2, n3, n4, n5, n6, n7);
            JOptionPane.showMessageDialog(a, exceptionstr);

        });

    

        JButton back=new JButton("Return");
        back.setBounds(620,400, 110, 30);
        back.setForeground(Color.white);
        back.setBackground(Color.green);
        a.add(back);

        back.addActionListener(e->{
            car();
            a.dispose();
        });
    }
    
    void viewcars(){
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
        String data = db.viewcars();
        
        JTextArea displayArea = new JTextArea(30, 70);
        displayArea.setEditable(false);
        displayArea.setFont(new Font("georgia", Font.PLAIN, 16));
        displayArea.setText(data);

        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBounds(60, 90, 600, 300);
        a.add(scrollPane);  

        JButton back=new JButton("Return");
        back.setBounds(620,400, 110, 30);
        back.setForeground(Color.white);
        back.setBackground(Color.green);
        a.add(back);
        back.addActionListener(e->{
            car();
            a.dispose();
        });
    }

    void deletecars(){
        JFrame a= new JFrame("Delete Cars");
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
        scrollPane.setBounds(60, 90, 300, 200);
        a.add(scrollPane);  


        JLabel plateno = new JLabel("Plate No:");
        plateno.setBounds(60, 310, 100, 30);
        plateno.setForeground(Color.white);
        a.add(plateno);

        JTextField platenoField = new JTextField();
        platenoField.setBounds(160, 310, 150, 30);
        a.add(platenoField);
        JButton delete=new JButton("Delete Car");
        delete.setBounds(620 ,350, 110, 30);
        delete.setForeground(Color.white);
        delete.setBackground(Color.green);
        a.add(delete);

        delete.addActionListener(e->{
            String n1=platenoField.getText();
            String exceptionstr= db.deleteCars(n1);

            if(exceptionstr.equals("No car found with the given plateno.")){
                JOptionPane.showMessageDialog(a, "No car found with the given Plate No.");
                return;
            }

            JOptionPane.showMessageDialog(a, exceptionstr);
        });

        JButton back=new JButton("Return");
        back.setBounds(620,400, 110, 30);
        back.setForeground(Color.white);
        back.setBackground(Color.green);
        a.add(back);
        back.addActionListener(e->{
            car();
            a.dispose();
        });
    }
}
