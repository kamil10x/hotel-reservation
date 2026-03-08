import javax.swing.*;
import java.awt.*;

public class LoginUI extends JFrame {

    JTextField user;
    JPasswordField pass;

    public LoginUI() {

        setTitle("Hotel System Login");
        setSize(350,200);
        setLayout(new GridLayout(3,2,10,10));

        add(new JLabel("Username"));
        user = new JTextField();
        add(user);

        add(new JLabel("Password"));
        pass = new JPasswordField();
        add(pass);

        JButton login = new JButton("Login");
        add(new JLabel());
        add(login);

        login.addActionListener(e -> authenticate());

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    void authenticate() {

        String u = user.getText();
        String p = new String(pass.getPassword());

        if(u.equals("admin") && p.equals("1234")) {

            JOptionPane.showMessageDialog(this,"Login Successful");

            new HotelUI();
            dispose();

        } else {

            JOptionPane.showMessageDialog(this,"Invalid Login");
        }
    }
}