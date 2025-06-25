import javax.swing.*;
import java.awt.event.*;
import java.awt.Font;
import java.awt.Color;
public class admin {
    void adminPortal(){
        JFrame a= new JFrame("Admin Portal");
        a.setBounds(400, 120, 800, 500);
        a.setBackground(Color.BLACK);
        a.setLayout(null);

        ImageIcon backgroundImg = new ImageIcon("src\\carbg.jpg"); // Use PNG or JPG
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

        JButton cars=new JButton("Cars");
        cars.setBounds(60,120, 110, 30);
        cars.setForeground(Color.white);
        cars.setBackground(Color.green);
        a.add(cars);

        cars.addActionListener(e->{
            cars c=new cars();
            c.car();
            a.dispose();
        });
        JButton transaction=new JButton("Transactions");
        transaction.setBounds(60,180, 110, 30);
        transaction.setForeground(Color.white);
        transaction.setBackground(Color.green);
        a.add(transaction);

        transaction.addActionListener(e->{
            a.dispose();
            transactionn t = new transactionn();
            t.transactionPortal();
        });

        JButton employee=new JButton("Employee");
        employee.setBounds(60,240, 110, 30);
        employee.setForeground(Color.white);
        employee.setBackground(Color.green);
        a.add(employee);

        employee.addActionListener(e->{
            employee e1= new employee();
            e1.Employee();
            a.dispose();
        });
        
        JButton back=new JButton("Return");
        back.setBounds(620,400, 110, 30);
        back.setForeground(Color.white);
        back.setBackground(Color.green);
        a.add(back);
                back.addActionListener(e->{
            login l=new login();
            l.loginPage();
            a.dispose();
        });
    
    JLabel dashboard= new JLabel("Dashboard");
    dashboard.setFont(new Font("georgia", Font.BOLD, 15));
    dashboard.setBounds(640,35,110,30);
    dashboard.setForeground(Color.white);
    dashboard.setBackground(Color.green);
    a.add(dashboard);
    }

}
