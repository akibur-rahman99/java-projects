package View;

import java.lang.*;
import javax.swing.*;
import java.awt.*;
import Models.*;
import Controllers.*;

public class ClientFrame extends JFrame
{
    private JLabel title, logMsg, signMsg, userIDLabel, accountNumberLabel, pinNumberLabel;
    private JTextField userIDField, accountNumberField;
    private JPasswordField pinNumberField;
    private JButton loginButton, signupButton, exitButton;
    private JPanel panel;
    
    public ClientFrame()
    {
        super("BANK");
        this.setSize(600, 400);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        this.panel = new JPanel();
        this.panel.setLayout(null);
        this.add(panel);
        
        
        this.title = new JLabel("Welcome to Bank");
        this.title.setBounds(200, 20, 200, 40);
        this.panel.add(title);
        
        
        this.logMsg = new JLabel("Log in into your account");
        this.logMsg.setBounds(40, 70, 200, 30);
        this.panel.add(logMsg);
        
        
        this.userIDLabel = new JLabel("User ID");
        this.userIDLabel.setBounds(40, 110, 100, 30);
        this.panel.add(userIDLabel);
        
        this.userIDField = new JTextField();
        this.userIDField.setBounds(150, 110, 200, 30);
        this.panel.add(userIDField);
        
        
        this.accountNumberLabel = new JLabel("Account Number");
        this.accountNumberLabel.setBounds(40, 150, 120, 30);
        this.panel.add(accountNumberLabel);
        
        this.accountNumberField = new JTextField();
        this.accountNumberField.setBounds(150, 150, 200, 30);
        this.panel.add(accountNumberField);
        
        
        this.pinNumberLabel = new JLabel("PIN Number");
        this.pinNumberLabel.setBounds(40, 190, 100, 30);
        this.panel.add(pinNumberLabel);
        
        this.pinNumberField = new JPasswordField();
        this.pinNumberField.setBounds(150, 190, 200, 30);
        this.panel.add(pinNumberField);
        
       
        this.loginButton = new JButton("Login");
        this.loginButton.setBounds(180, 230, 110, 30);
        this.panel.add(loginButton);
        
        
        this.signMsg = new JLabel("Create a new account");
        this.signMsg.setBounds(40, 270, 160, 30);
        this.panel.add(signMsg);
        
        
        this.signupButton = new JButton("SignUp");
        this.signupButton.setBounds(180, 270, 110, 30);
        this.panel.add(signupButton);
        
        
        this.exitButton = new JButton("Back");
        this.exitButton.setBounds(180, 310, 110, 30);
        this.panel.add(exitButton);
    }

    
}
