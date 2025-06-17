import javax.swing.*;
import java.awt.*;
import java.awt.font.*;
import java.awt.color.*;
import javax.swing.event.*;
public class employee{
    void Employee(){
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

        JButton AddEmployee=new JButton("Add Employee");
        AddEmployee.setBounds(60,120, 110, 30);
        AddEmployee.setForeground(Color.white);
        AddEmployee.setBackground(Color.green);
        a.add(AddEmployee);
            AddEmployee.addActionListener(e->{
            addemp em=new addemp();
            em.addemployee();
            a.dispose();
        });

        JButton ViewEmployee=new JButton("View Employee");
        ViewEmployee.setBounds(60,180, 110, 30);
        ViewEmployee.setForeground(Color.white);
        ViewEmployee.setBackground(Color.green);
        a.add(ViewEmployee);

        JButton DelereEmployee=new JButton("Delete Employee");
        DelereEmployee.setBounds(60,240, 110, 30);
        DelereEmployee.setForeground(Color.white);
        DelereEmployee.setBackground(Color.green);
        a.add(DelereEmployee);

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
    
    JLabel employeePortal= new JLabel("Employee Portal");
    employeePortal.setFont(new Font("georgia", Font.BOLD, 15));
    employeePortal.setBounds(640,35,110,30);
    employeePortal.setForeground(Color.white);
    employeePortal.setBackground(Color.green);
    a.add(employeePortal);

    }
    
}
