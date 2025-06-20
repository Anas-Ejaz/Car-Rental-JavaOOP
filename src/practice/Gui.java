package practice;
import javax.swing.*;
import java.awt.*;

public class Gui {
 
    void guiForm(){
        JFrame f=new JFrame("ANNS");
        f.setBounds(100, 100, 600, 400);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new BorderLayout());
        JLabel a = new JLabel("Mi ANNS Application");
        JSeparator s=new JSeparator();
        s.setBounds(0, 0, 600, 1);
        a.setFont(new Font("Arial", Font.BOLD, 20));
        f.setVisible(true);
    }



}
