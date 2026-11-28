package View;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import Models.*;
import Controllers.*;

public class EmployeeFrame extends JFrame
{
	private JLabel title;
	private JButton joinButton,balanceButton,UpassButton,salaryButton;
	private JPanel panel;
	
	public EmployeeFrame()
	{
		super("Employee");
		this.setSize(600, 400);
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		this.panel=new JPanel();
		this.panel.setLayout(null);
		this.add(panel);
		
		this.title = new JLabel("Welcome Employee");
		this.title.setBounds(200,20,190,40);
		this.panel.add(title);
		
		this.balanceButton = new JButton("View Balance");
		this.balanceButton.setBounds(110,70,145,30);
		this.panel.add(balanceButton);
		
		this.joinButton = new JButton("Join Date");
		this.joinButton.setBounds(290,70,100,30);
		this.panel.add(joinButton);
		
		this.UpassButton = new JButton("Update Password");
		this.UpassButton.setBounds(110,110,145,30);
		this.panel.add(UpassButton);
		
		this.salaryButton = new JButton("Salary");
		this.salaryButton.setBounds(290,110,100,30);
		this.panel.add(salaryButton);
	}
}

		