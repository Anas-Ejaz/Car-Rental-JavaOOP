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
            addcars ac=new addcars();
            ac.addcars();
            a.dispose();
        });

        JButton viewcars=new JButton("View Cars");
        viewcars.setBounds(60,180, 110, 30);
        viewcars.setForeground(Color.white);
        viewcars.setBackground(Color.green);
        a.add(viewcars);

        JButton deletecars=new JButton("Delete Cars");
        deletecars.setBounds(60,240, 110, 30);
        deletecars.setForeground(Color.white);
        deletecars.setBackground(Color.green);
        a.add(deletecars);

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
    
}
