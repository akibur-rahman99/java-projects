import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

public class LoginFrame extends JFrame implements ActionListener {
    private JTextField userField;
    private JPasswordField passField;
    private JButton loginButton, exitButton;
    private JLabel imageLabel;

    public LoginFrame() {
        setTitle("Login");
        setSize(400, 400); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        String imagePath = "AIUB.png";
        
        // Debugging statement to check the image path
        System.out.println("Image path: " + imagePath);

        try {
            File imageFile = new File(imagePath);
            if (!imageFile.exists()) {
                throw new Exception("Image file does not exist at: " + imagePath);
            }
            ImageIcon icon = new ImageIcon(imagePath);
            Image img = icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
            icon = new ImageIcon(img);

            imageLabel = new JLabel(icon);
            imageLabel.setBounds(150, 10, 100, 100);
            add(imageLabel);

            // Debugging statement to check if image was successfully loaded
            System.out.println("Image loaded successfully");
        } catch (Exception ex) {
            System.out.println(ex.getMessage()); // Print error message if image fails to load
        }

        JLabel userLabel = new JLabel("Username:");
        JLabel passLabel = new JLabel("Password:");

        userField = new JTextField();
        passField = new JPasswordField();
        loginButton = new JButton("Login");
        exitButton = new JButton("Exit");

        userLabel.setBounds(60, 120, 80, 30);
        userField.setBounds(140, 120, 120, 30);
        passLabel.setBounds(60, 160, 80, 30);
        passField.setBounds(140, 160, 120, 30);
        loginButton.setBounds(60, 200, 90, 30);
        exitButton.setBounds(260, 200, 60, 30);

        add(userLabel);
        add(userField);
        add(passLabel);
        add(passField);
        add(loginButton);
        add(exitButton);

        loginButton.addActionListener(this);
        exitButton.addActionListener(this);
        
        // Debugging statement to check if the frame was set visible
        System.out.println("LoginFrame initialized");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginButton) {
            String username = userField.getText();
            String password = new String(passField.getPassword());

            if (StudentManagementSystem.users.containsKey(username) &&
                StudentManagementSystem.users.get(username).equals(password)) {
                new RegistrationFrame().setVisible(true);
                dispose(); 
            } else {
                JOptionPane.showMessageDialog(this, "Ask Authority for Password");
            }
        } else if (e.getSource() == exitButton) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new LoginFrame().setVisible(true);
    }
}
