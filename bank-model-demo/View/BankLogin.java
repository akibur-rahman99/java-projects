package View;

import java.lang.*;
import javax.swing.*;
import java.awt.event.*;
import Models.*;
import Controllers.*;

public class BankLogin extends JFrame implements ActionListener{
	
private JPanel panel ;
private JLabel titleLabel,userLabel,passLabel,signUpLabel;
private JTextField userText;
private JPasswordField pass;
private JButton login,exit,signUp,fpass;

public BankLogin()
{
super("Bank Login Frame");
this.setSize(550,350);
this.setLocationRelativeTo(null);
this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

this.panel=new JPanel();
this.panel.setLayout(null);

this.titleLabel=new JLabel("Welcome To UBank");
this.titleLabel.setBounds(230,20,120,30);
this.panel.add(titleLabel);

this.userLabel=new JLabel("User ID:");
this.userLabel.setBounds(60,64,100,15);
this.panel.add(userLabel);

this.passLabel=new JLabel("Password:");
this.passLabel.setBounds(60,100,100,15);
this.panel.add(passLabel);
this.add(panel);

this.userText=new JTextField();
this.userText.setBounds(125,60,120,25);
this.panel.add(userText);

this.pass=new JPasswordField();
this.pass.setBounds(125,96,120,25);
this.panel.add(pass);
	
this.login=new JButton("Login");
this.login.setBounds(180,200,80,25);
this.panel.add(login);

this.exit=new JButton("Exit");
this.exit.setBounds(265,200,80,25);
this.exit.addActionListener(this);
this.panel.add(exit);

this.fpass=new JButton("Forgot Password");
this.fpass.setBounds(180,230,165,25);
this.panel.add(fpass);


this.signUpLabel=new JLabel("New in UBank?");
this.signUpLabel.setBounds(400,60,100,15);
this.panel.add(signUpLabel);

this.signUp=new JButton("SignUp");
this.signUp.setBounds(400,80,80,20);
this.signUp.addActionListener(this);
this.panel.add(signUp);


	
}

public void actionPerformed(ActionEvent ae)
	{
		String command= ae.getActionCommand();
		

		
		if(command.equals(signUp.getText()))
		{
			BankSignUp suf=new BankSignUp();
			this.setVisible(false);
			suf.setVisible(true);
		}
		
		if(command.equals(exit.getText()))
		{
			
		}
		
	
}



}
