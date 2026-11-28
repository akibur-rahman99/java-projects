import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegisterFrame extends JFrame implements ActionListener {
    private JTextField nameField;
    private JSpinner ageSpinner;
    private JComboBox<String> departmentBox;
    private JRadioButton maleButton, femaleButton, hijlaButton;
    private JCheckBox course6Box, course9Box, course12Box, course15Box;
    private JButton registerButton, backButton;

    public RegisterFrame() {
        setTitle("User Registration");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(new Color(173, 216, 230)); // Light green background

        JLabel nameLabel = new JLabel("Name:");
        JLabel ageLabel = new JLabel("Age:");
        JLabel departmentLabel = new JLabel("Department:");
        JLabel genderLabel = new JLabel("Gender:");
        JLabel courseLabel = new JLabel("Courses:");

        nameField = new JTextField();
        SpinnerModel ageModel = new SpinnerNumberModel(18, 18, 60, 1); // Min: 18, Max: 60
        ageSpinner = new JSpinner(ageModel);

        String[] departments = {"FST", "FASS", "FBA", "FS"};
        departmentBox = new JComboBox<>(departments);

        maleButton = new JRadioButton("Male");
        femaleButton = new JRadioButton("Female");
        hijlaButton = new JRadioButton("Hijla");
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleButton);
        genderGroup.add(femaleButton);
        genderGroup.add(hijlaButton);

        course6Box = new JCheckBox("6");
        course9Box = new JCheckBox("9");
        course12Box = new JCheckBox("12");
        course15Box = new JCheckBox("15");

        registerButton = new JButton("Register");
        backButton = new JButton("Back");

        nameLabel.setBounds(50, 50, 100, 30);
        nameField.setBounds(150, 50, 200, 30);
        ageLabel.setBounds(50, 90, 100, 30);
        ageSpinner.setBounds(150, 90, 200, 30);
        departmentLabel.setBounds(50, 130, 100, 30);
        departmentBox.setBounds(150, 130, 200, 30);
        genderLabel.setBounds(50, 170, 100, 30);
        maleButton.setBounds(150, 170, 60, 30);
        femaleButton.setBounds(210, 170, 80, 30);
        hijlaButton.setBounds(290, 170, 60, 30);
        courseLabel.setBounds(50, 210, 100, 30);
        course6Box.setBounds(150, 210, 60, 30);
        course9Box.setBounds(210, 210, 60, 30);
        course12Box.setBounds(270, 210, 60, 30);
        course15Box.setBounds(330, 210, 60, 30);
        registerButton.setBounds(100, 270, 90, 30);
        backButton.setBounds(250, 270, 90, 30);

        add(nameLabel);
        add(nameField);
        add(ageLabel);
        add(ageSpinner);
        add(departmentLabel);
        add(departmentBox);
        add(genderLabel);
        add(maleButton);
        add(femaleButton);
        add(hijlaButton);
        add(courseLabel);
        add(course6Box);
        add(course9Box);
        add(course12Box);
        add(course15Box);
        add(registerButton);
        add(backButton);

        registerButton.addActionListener(this);
        backButton.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == registerButton) {
            // Registration logic here
            JOptionPane.showMessageDialog(this, "Registered Successfully!");
            new LoginFrame().setVisible(true);
            this.dispose();
        } else if (e.getSource() == backButton) {
            new LoginFrame().setVisible(true);
            this.dispose();
        }
    }
}
