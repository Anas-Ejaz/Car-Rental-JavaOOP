import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class addemp {
    
    void addemployee(){
        JFrame a= new JFrame("Add Employee");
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

        JButton add=new JButton("Add Employee");
        add.setBounds(620 ,350, 110, 30);
        add.setForeground(Color.white);
        add.setBackground(Color.green);
        a.add(add);

        JLabel name = new JLabel("Name:");
        name.setBounds(60, 90, 100, 30);
        name.setForeground(Color.white);
        a.add(name);
        JTextField nameField = new JTextField();
        nameField.setBounds(160, 90, 150, 30); 
        a.add(nameField);

        JLabel age = new JLabel("Age:");
        age.setBounds(60, 145, 100, 30);
        age.setForeground(Color.white);
        a.add(age);
        JTextField ageField = new JTextField();
        ageField.setBounds(160, 145, 150, 30); 
        a.add(ageField);
    
        JLabel Salary = new JLabel("Salary:");
        Salary.setBounds(60, 200, 100, 30);
        Salary.setForeground(Color.white);
        a.add(Salary);
        JTextField SalaryField = new JTextField();
        SalaryField.setBounds(160, 200, 150, 30); 
        a.add(SalaryField);

        JLabel HireDate= new JLabel("Hire Date:");
        HireDate.setBounds(60, 255, 100, 30);
        HireDate.setForeground(Color.white);
        a.add(HireDate);
        JTextField HireDateField = new JTextField();
        HireDateField.setBounds(160, 255, 150, 30); 
        a.add(HireDateField);

        JLabel Department= new JLabel("Department:");
        Department.setBounds(60, 420, 100, 30); 
        Department.setForeground(Color.white);
        a.add(Department);
        JTextField DepartmentField = new JTextField();
        DepartmentField.setBounds(160, 420, 150, 30); 
        a.add(DepartmentField);

        JLabel Designation= new JLabel("Designation:");
        Designation.setBounds(60, 310, 100, 30);
        Designation.setForeground(Color.white);
        a.add(Designation);
        JTextField DesignationField = new JTextField();
        DesignationField.setBounds(160, 310, 150, 30); 
        a.add(DesignationField);

        JLabel Phone = new JLabel("Phone:");
        Phone.setBounds(60, 365, 100, 30);
        Phone.setForeground(Color.white);
        a.add(Phone);
        JTextField PhoneField = new JTextField();
        PhoneField.setBounds(160, 365, 150, 30); 
        a.add(PhoneField);

    

        JButton back=new JButton("Return");
        back.setBounds(620,400, 110, 30);
        back.setForeground(Color.white);
        back.setBackground(Color.green);
        a.add(back);

        back.addActionListener(e->{
            employee E=new employee();
            E.Employee();
            a.dispose();
        });
    }
}
