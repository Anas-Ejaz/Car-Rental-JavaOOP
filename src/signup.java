import javax.swing.*;
import java.awt.Color;
import java.awt.Font;
public class signup {

    void signUp(){
        JFrame f = new JFrame("Login");
        f.setBounds(400,120,800, 500);
        f.setBackground(Color.BLACK);
        f.setLayout(null);

        JPanel imagePanel = new JPanel();
        imagePanel.setBounds(0, 0, 400, 500);
        imagePanel.setLayout(null);
        JLabel imageLabel = new JLabel(new ImageIcon("src\\mainImage.png")); 
        imageLabel.setBounds(0, 0, 400, 500);
        imagePanel.add(imageLabel);
        f.add(imagePanel);

        JPanel signupPanel = new JPanel();
        signupPanel.setBounds(400, 0, 400, 500);
        signupPanel.setLayout(null);
        signupPanel.setBackground(Color.BLACK);
        f.add(signupPanel);
        JLabel heading = new JLabel("SIGNUP");
        heading.setForeground(Color.WHITE);
        heading.setBounds(40, 10, 300, 30);
        heading.setFont(new Font("georgia", Font.BOLD, 25));

        JSeparator underline = new JSeparator();
        underline.setBounds(37, 40, 115, 10); 
        underline.setForeground(Color.YELLOW);

        signupPanel.add(heading);
        signupPanel.add(underline);


        JLabel username = new JLabel("Username");
        username.setBounds(100, 50, 100, 30);
        username.setForeground(Color.WHITE);
        signupPanel.add(username);
        
        JTextField userText = new JTextField();
        userText.setBounds(200, 50, 100, 30);
        signupPanel.add(userText);
        
        JLabel password = new JLabel("Password");
        password.setBounds(100, 100, 100, 30);
        password.setForeground(Color.WHITE); 
        signupPanel.add(password);
        
        JPasswordField passwordText = new JPasswordField();
        passwordText.setBounds(200, 100, 100, 30);
        signupPanel.add(passwordText);
        
        JLabel confirmPassword = new JLabel("Confirm Password");
        confirmPassword.setBounds(100, 150, 220 , 30);
        confirmPassword.setForeground(Color.WHITE);
        signupPanel.add(confirmPassword);
        
        JPasswordField confirmPasswordText = new JPasswordField();
        confirmPasswordText.setBounds(210, 150, 100, 30);
        signupPanel.add(confirmPasswordText);

        JLabel phone=new JLabel("Phone");
        phone.setBounds(100, 200, 220, 30);
        phone.setForeground(Color.WHITE);
        signupPanel.add(phone);

        JTextField phoneField=new JTextField();
        phoneField.setBounds(210, 200, 100, 30);
        signupPanel.add(phoneField);

        JLabel address=new JLabel("Address");
        address.setBounds(100, 250, 220, 30);
        address.setForeground(Color.WHITE);
        signupPanel.add(address);

        JTextField addressField= new JTextField();
        addressField.setBounds(210, 250, 100, 30);
        signupPanel.add(addressField);

        JButton SignUpButton = new JButton("Sign Up");
        SignUpButton.setBounds(150, 300, 100, 30);
        SignUpButton.setForeground(Color.WHITE);
        SignUpButton.setBackground(Color.GREEN); 
        signupPanel.add(SignUpButton);

        SignUpButton.addActionListener(e->{
            String user = userText.getText();
            String pass = new String(passwordText.getPassword());
            String confirmPass = new String(confirmPasswordText.getPassword());
            String ad = addressField.getText();
            int phoneNo = Integer.parseInt(phoneField.getText());
            
            if(pass.equals(confirmPass)){
                database d = new database();
                String exceptionStr = d.signUp(user, pass, phoneNo, ad);
                f.dispose();
                login l = new login();
                l.loginPage();
                JOptionPane.showMessageDialog(f, exceptionStr);
            } else {
                JOptionPane.showMessageDialog(f, "Password Mismatch");
            }
        });
        JButton back= new JButton("Return");
        back.setBounds(150, 345, 100, 30);
        back.setForeground(Color.WHITE);
        back.setBackground(Color.GREEN); 
        signupPanel.add(back);

        back.addActionListener(e->{
            login l=new login();
            l.loginPage();
            f.dispose();

        });
        f.setVisible(true);
    }

}