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
        JLabel imageLabel = new JLabel(new ImageIcon("src\\mainImage.png")); // Replace with your image path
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
        underline.setBounds(37, 40, 115, 10); // X, Y just below label, width, height (thickness)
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
        confirmPasswordText.setBounds(210, 150, 100, 30); // moved further right
        signupPanel.add(confirmPasswordText);
        
        JButton loginButton = new JButton("Login");
        loginButton.setBounds(150, 200, 100, 30);
        loginButton.setForeground(Color.WHITE);
        loginButton.setBackground(Color.GREEN); 
        signupPanel.add(loginButton);

        loginButton.addActionListener(e->{
            String user = userText.getText();
            String pass = new String(passwordText.getPassword());
            String confirmPass = new String(confirmPasswordText.getPassword());
            
            if(pass.equals(confirmPass)){
                f.dispose();
                login l = new login();
                l.loginPage();
                JOptionPane.showMessageDialog(f, "SignUp Successful");
            } else {
                JOptionPane.showMessageDialog(f, "Password Mismatch");
            }
        });

        f.setVisible(true);

    }

}