package View;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import Models.*;
import Controllers.*;

public class TransactionFrame extends JFrame {
    private JLabel title, amountLabel, userIdLabel, pinLabel;
    private JPanel panel;
    private JTextField amountField, userIdField;
    private JPasswordField pinField;
    private JButton depositButton, withdrawButton, exitButton;

    public TransactionFrame() {
        super("Transaction System");
        this.setSize(600, 400);
		this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        this.panel = new JPanel();
        this.panel.setLayout(null); // Use null layout for manual positioning
        this.add(panel);

        this.title = new JLabel("Transaction");
        this.title.setBounds(200, 20, 140, 25);
        this.panel.add(title);

        // User ID Label and TextField
        this.userIdLabel = new JLabel("User ID: ");
        this.userIdLabel.setBounds(50, 70, 100, 20);
        this.panel.add(userIdLabel);

        this.userIdField = new JTextField();
        this.userIdField.setBounds(150, 70, 120, 25);
        this.panel.add(userIdField);

        // PIN Number Label and PasswordField
        this.pinLabel = new JLabel("PIN Number: ");
        this.pinLabel.setBounds(50, 110, 100, 20);
        this.panel.add(pinLabel);

        this.pinField = new JPasswordField();
        this.pinField.setBounds(150, 110, 120, 25);
        this.panel.add(pinField);

        // Amount Label and TextField
        this.amountLabel = new JLabel("Enter Amount: ");
        this.amountLabel.setBounds(50, 150, 100, 20);
        this.panel.add(amountLabel);

        this.amountField = new JTextField();
        this.amountField.setBounds(150, 150, 120, 25);
        this.panel.add(amountField);

        // Deposit Button
        this.depositButton = new JButton("Deposit");
        this.depositButton.setBounds(50, 200, 120, 30);
        this.panel.add(depositButton);

        // Withdraw Button
        this.withdrawButton = new JButton("Withdraw Money");
        this.withdrawButton.setBounds(180, 200, 140, 30);
        this.panel.add(withdrawButton);

        // Exit Button (Positioned at the bottom)
        this.exitButton = new JButton("Exit");
        this.exitButton.setBounds(250, 280, 80, 30); // Positioning at the bottom center
        this.panel.add(exitButton);
    }
}
