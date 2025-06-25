import javax.swing.*;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.*;

public class login {
    void loginPage(){
        JFrame f = new JFrame("Login");
        f.setBounds(400, 120, 800, 500);
        f.setLayout(null);
        f.setBackground(Color.BLACK);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel imagePanel = new JPanel();
        imagePanel.setBounds(0, 0, 400, 500);
        imagePanel.setLayout(null);

        JLabel imageLabel = new JLabel(new ImageIcon("src\\mainImage.png")); 
        imageLabel.setBounds(0, 0, 400, 500);
        imagePanel.add(imageLabel);

        JPanel loginPanel = new JPanel();
        loginPanel.setBounds(400, 0, 400, 500);
        loginPanel.setLayout(null);
        loginPanel.setBackground(Color.BLACK);

        JLabel heading = new JLabel("LOGIN");
        heading.setForeground(Color.WHITE);
        heading.setBounds(40, 10, 200, 30);
        heading.setFont(new Font("georgia", Font.BOLD, 25));
        JSeparator underline = new JSeparator();
        underline.setBounds(37, 40, 96, 10); 
        underline.setForeground(Color.yellow);
        
        loginPanel.add(heading);
        loginPanel.add(underline);
        loginPanel.add(heading);
        
        JLabel username = new JLabel("Username");
        username.setForeground(Color.WHITE);
        username.setBounds(50, 50, 100, 30);
        loginPanel.add(username);

        JTextField userText = new JTextField();
        userText.setBounds(150, 50, 150, 30);
        loginPanel.add(userText);

        JLabel password = new JLabel("Password");
        password.setForeground(Color.WHITE);
        password.setBounds(50, 100, 100, 30);
        loginPanel.add(password);

        JPasswordField passwordText = new JPasswordField();
        passwordText.setBounds(150, 100, 150, 30);
        loginPanel.add(passwordText);

        JButton loginButton = new JButton("Login");
        loginButton.setBounds(100, 160, 150, 30);
        loginButton.setForeground(Color.WHITE);
        loginButton.setBackground(Color.GREEN); 
        loginPanel.add(loginButton);
 
        JButton signUpButton = new JButton("Sign Up");
        signUpButton.setForeground(Color.WHITE);
        signUpButton.setBackground(Color.GREEN);
        loginButton.setBounds(150, 155, 100, 30);  
        signUpButton.setBounds(150, 200, 100, 30);

        loginPanel.add(signUpButton);

        loginButton.addActionListener(e -> {
            String user = userText.getText();
            String pass = new String(passwordText.getPassword());
            
            database d = new database();
            if (d.verifyUser(user, pass)) { 
                JOptionPane.showMessageDialog(f, "Login Successful");
                f.dispose();
                admin a= new admin(); 
                a.adminPortal();
            } else if (d.verifyCustomer(user, pass)) {
                JOptionPane.showMessageDialog(f, "Login Successful");
                f.dispose();
                customer c = new customer(user, pass);
                c.customerPortal();
            } else {
                JOptionPane.showMessageDialog(f, "Login Failed");
            }
        });

        signUpButton.addActionListener(e -> {
            f.dispose();
            signup s = new signup();
            s.signUp();
        });  
        f.add(imagePanel);
        f.add(loginPanel);
        f.setVisible(true);
    }
}