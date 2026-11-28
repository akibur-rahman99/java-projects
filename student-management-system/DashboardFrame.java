import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class DashboardFrame extends JFrame {
    public DashboardFrame() {
        setTitle("Dashboard");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel dashboardLabel = new JLabel("Registered Students", JLabel.CENTER);
        dashboardLabel.setFont(new Font("Arial", Font.BOLD, 20));

        // Sample data for the dashboard
        String[] columns = {"Name", "Age", "Department"};
        String[][] data = {{"Alice", "20", "FST"}, {"Bob", "22", "FBA"}, {"Charlie", "21", "FASS"}};

        JTable studentTable = new JTable(data, columns);
        JScrollPane scrollPane = new JScrollPane(studentTable);

        add(dashboardLabel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            this.dispose();
        });

        add(backButton, BorderLayout.SOUTH);
    }
}
