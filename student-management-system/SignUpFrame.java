import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SignUpFrame extends JFrame implements ActionListener {
    private JTextField userField;
    private JPasswordField passField;
    private JButton signUpButton, backButton;

    public SignUpFrame() {
        setTitle("Sign Up");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel userLabel = new JLabel("New Username:");
        JLabel passLabel = new JLabel("New Password:");

        userField = new JTextField();
        passField = new JPasswordField();
        signUpButton = new JButton("Sign Up");
        backButton = new JButton("Back");

        userLabel.setBounds(30, 30, 120, 30);
        userField.setBounds(150, 30, 120, 30);
        passLabel.setBounds(30, 70, 120, 30);
        passField.setBounds(150, 70, 120, 30);
        signUpButton.setBounds(30, 110, 90, 30);
        backButton.setBounds(150, 110, 90, 30);

        add(userLabel);
        add(userField);
        add(passLabel);
        add(passField);
        add(signUpButton);
        add(backButton);

        signUpButton.addActionListener(this);
        backButton.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == signUpButton) {
            String username = userField.getText();
            String password = new String(passField.getPassword());

            if (!username.isEmpty() && !password.isEmpty()) {
                StudentManagementSystem.users.put(username, password);
                JOptionPane.showMessageDialog(this, "User signed up successfully!");
                new LoginFrame();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Please fill out all fields.");
            }
        } else if (e.getSource() == backButton) {
            new LoginFrame();
            dispose();
        }
    }

    public static void main(String[] args) {
        new SignUpFrame().setVisible(true);
    }
}
