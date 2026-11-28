package View;
import javax.swing.*;
import java.awt.*;
import Models.*;
import Controllers.*;

public class AccountSignUp extends JFrame
{
    private JLabel title, userID, accountNO, pinNum, accountType;
    private JRadioButton r1, r2;
    private ButtonGroup bg;
    private JPasswordField pinField;
    private JPanel panel;
    private JTextField accountField, userField;

    public AccountSignUp()
    {
        super("Sign Up");
        this.setSize(600, 400);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        this.panel = new JPanel();
        this.panel.setLayout(null);
        this.add(panel);

        // Title Label
        this.title = new JLabel("Sign UP Into Account");
        this.title.setBounds(200, 20, 200, 25);  // Adjusted width for better centering
        this.panel.add(title);

        // User ID Label
        this.userID = new JLabel("User ID");
        this.userID.setBounds(50, 70, 100, 20);  // Adjusted x and width for consistency
        this.panel.add(userID);

        // User ID Text Field
        this.userField = new JTextField();
        this.userField.setBounds(160, 70, 200, 25);  // Adjusted width for better sizing
        this.panel.add(userField);

        // Account Number Label
        this.accountNO = new JLabel("Account Number");
        this.accountNO.setBounds(50, 110, 120, 20);  // Adjusted position for consistency
        this.panel.add(accountNO);

        // Account Number Text Field
        this.accountField = new JTextField();
        this.accountField.setBounds(160, 110, 200, 25);  // Adjusted width for better sizing
        this.panel.add(accountField);

        // Pin Number Label
        this.pinNum = new JLabel("Pin Number");
        this.pinNum.setBounds(50, 150, 100, 20);  // Adjusted position for consistency
        this.panel.add(pinNum);

        // Pin Number Field
        this.pinField = new JPasswordField();
        this.pinField.setBounds(160, 150, 200, 25);  // Adjusted width for better sizing
        this.panel.add(pinField);

        // Account Type Label
        this.accountType = new JLabel("Account Type");
        this.accountType.setBounds(50, 190, 120, 20);  // Adjusted position for consistency
        this.panel.add(accountType);

        // Savings Radio Button
        this.r1 = new JRadioButton("Savings");
        this.r1.setBounds(160, 190, 100, 25);  // Adjusted width for consistency
        this.panel.add(r1);

        // Current Radio Button
        this.r2 = new JRadioButton("Current");
        this.r2.setBounds(270, 190, 100, 25);  // Adjusted width for consistency
        this.panel.add(r2);

        // Grouping the Radio Buttons
        this.bg = new ButtonGroup();
        bg.add(r1);
        bg.add(r2);
    }

   
}
