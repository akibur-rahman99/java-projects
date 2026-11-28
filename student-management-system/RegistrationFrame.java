import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegistrationFrame extends JFrame implements ActionListener {
    private JTextField nameField, ageField, courseField;
    private JButton registerButton, viewButton, backButton, exitButton;

    public RegistrationFrame() {
        setTitle("Student Registration");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel nameLabel = new JLabel("Name:");
        JLabel ageLabel = new JLabel("Age:");
        JLabel courseLabel = new JLabel("Course:");

        nameField = new JTextField();
        ageField = new JTextField();
        courseField = new JTextField();
        registerButton = new JButton("Register");
        viewButton = new JButton("View Students");
        backButton = new JButton("Back");
        exitButton = new JButton("Exit");

        nameLabel.setBounds(30, 30, 80, 30);
        nameField.setBounds(120, 30, 200, 30);
        ageLabel.setBounds(30, 70, 80, 30);
        ageField.setBounds(120, 70, 200, 30);
        courseLabel.setBounds(30, 110, 80, 30);
        courseField.setBounds(120, 110, 200, 30);
        registerButton.setBounds(30, 160, 100, 30);
        viewButton.setBounds(140, 160, 140, 30);
        backButton.setBounds(290, 160, 60, 30);
        exitButton.setBounds(290, 210, 60, 30);

        add(nameLabel);
        add(nameField);
        add(ageLabel);
        add(ageField);
        add(courseLabel);
        add(courseField);
        add(registerButton);
        add(viewButton);
        add(backButton);
        add(exitButton);

        registerButton.addActionListener(this);
        viewButton.addActionListener(this);
        backButton.addActionListener(this);
        exitButton.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == registerButton) {
            String name = nameField.getText();
            int age;
            try {
                age = Integer.parseInt(ageField.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number for age.");
                return;
            }
            String course = courseField.getText();
            StudentManagementSystem.students.add(new Student(name, age, course));
            JOptionPane.showMessageDialog(this, "Student Registered!");
            nameField.setText("");
            ageField.setText("");
            courseField.setText("");
        } else if (e.getSource() == viewButton) {
            new ViewStudentsFrame();
        } else if (e.getSource() == backButton) {
            new LoginFrame();
            dispose();
        } else if (e.getSource() == exitButton) {
            System.exit(0);
        }
    }
}
