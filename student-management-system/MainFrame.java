import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainFrame extends JFrame {
    public MainFrame() {
        setTitle("AIUB PORTAL");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());

        JButton loginButton = new JButton("Login");
        JButton signUpButton = new JButton("Sign Up");
        JButton exitButton = new JButton("Exit");

        loginButton.addActionListener(e -> new LoginFrame());
        signUpButton.addActionListener(e -> new RegistrationFrame());
        exitButton.addActionListener(e -> System.exit(0));

        add(loginButton);
        add(signUpButton);
        add(exitButton);

        setVisible(true);
    }
}
