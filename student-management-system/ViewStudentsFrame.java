import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ViewStudentsFrame extends JFrame implements ActionListener {
    private JTextArea studentArea;
    private JButton backButton, exitButton;

    public ViewStudentsFrame() {
        setTitle("Registered Students");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        studentArea = new JTextArea();
        studentArea.setEditable(false);

        // Display registered students
        StringBuilder studentList = new StringBuilder();
        for (Student student : StudentManagementSystem.students) {
            studentList.append(student.toString()).append("\n");
        }
        studentArea.setText(studentList.toString());

        JScrollPane scrollPane = new JScrollPane(studentArea);
        backButton = new JButton("Back");
        exitButton = new JButton("Exit");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(backButton);
        buttonPanel.add(exitButton);

        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        backButton.addActionListener(this);
        exitButton.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == backButton) {
            dispose();
        } else if (e.getSource() == exitButton) {
            System.exit(0);
        }
    }
}
