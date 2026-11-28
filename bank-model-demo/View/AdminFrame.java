package View;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import Models.*;
import Controllers.*;

public class AdminFrame extends JFrame
{
	private JLabel title;
	private JButton viewButton,CpassButton;
	private JPanel panel;
	
	public AdminFrame()
	{
		super("Admin");
		this.setSize(600, 400);
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		this.panel=new JPanel();
		this.panel.setLayout(null);
		this.add(panel);
		
		this.title = new JLabel("Admin Control");
		this.title.setBounds(220,20,190,40);
		this.title.setFont(new Font("Arial", Font.BOLD, 17));
		this.panel.add(title);
		
		this.viewButton = new JButton("View Transaction");
		this.viewButton.setBounds(110,100,145,30);
		this.panel.add(viewButton);
		
		this.CpassButton = new JButton("Change Password");
		this.CpassButton.setBounds(290,100,140,30);
		this.panel.add(CpassButton);
	}
}