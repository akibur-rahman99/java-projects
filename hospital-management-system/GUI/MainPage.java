package GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import MainList.*;
import Main.*;
import FILE.*;

public class MainPage extends JFrame implements ActionListener{
    JButton PatientManage, DoctorManage, NurseManage, RoomManage,logoutBT, RegBT;
	Loginmain login;
    Font font = new Font("cambria", Font.PLAIN, 20);
	Font fontAllTitle = new Font("ADLaM Display", Font.PLAIN, 20);
	Font fontMang = new Font("cambria", Font.PLAIN, 15);
	Font fontHOMP = new Font("Cambria",Font.PLAIN,30);
	DoctorList doctors = new DoctorList(100);
	PatientList patients = new PatientList(100);
	NurseList nurses = new NurseList(100);
    
	public MainPage(Loginmain login) {
        super("Main Page");
        this.setSize(1100, 700);
        this.setLocation(200, 80);
        this.setLayout(null);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);

		this.login = login;
		Filemain.loadAllDoctors(doctors);
		Filemain.loadAllPatients(patients);
		Filemain.loadAllNurses(nurses);
		
        PatientManage = new JButton();
		PatientManage.setIcon(new ImageIcon("./Resources/female-patient-lay-in-hospital-bed-vector-31758116_130x130.jpg"));
        PatientManage.setBounds(650, 100, 130, 130);
        PatientManage.setFont(fontAllTitle);
        PatientManage.addActionListener(this);
        this.add(PatientManage);
		
		JLabel pLabe = new JLabel("Patient");
        pLabe.setBounds(680, 240, 100, 25);
        pLabe.setFont(font);
        this.add(pLabe);
		
		JLabel dLabe = new JLabel("Doctor");
        dLabe.setBounds(885, 240, 100, 25);
        dLabe.setFont(font);
        this.add(dLabe);
		
		DoctorManage = new JButton();
        DoctorManage.setBounds(855, 100, 130, 130);
		DoctorManage.setIcon(new ImageIcon("./Resources/9444739_130x130.jpg"));
        DoctorManage.setFont(fontAllTitle);
        DoctorManage.addActionListener(this);
        this.add(DoctorManage);
		
		NurseManage = new JButton();
        NurseManage.setBounds(753, 285, 130, 130);
		NurseManage.setIcon(new ImageIcon("./Resources/360_F_185461775_hOtNw5K9ajrEBG8Wxtj6RWFqX1TgewAC_130x130.jpg"));
        NurseManage.setFont(fontAllTitle);
        NurseManage.addActionListener(this);
        this.add(NurseManage);
		
		JLabel nLabe = new JLabel("Nurse");
        nLabe.setBounds(790, 425, 100, 25);
        nLabe.setFont(font);
        this.add(nLabe);
		
		RoomManage = new JButton();
        RoomManage.setBounds(650, 480, 335, 130);
		RoomManage.setIcon(new ImageIcon("./Resources/Asset-1-1_1_335x130.png"));
        RoomManage.setFont(fontHOMP);
        RoomManage.addActionListener(this);
        this.add(RoomManage);
		
		JLabel mLabe = new JLabel("Management");
        mLabe.setBounds(770, 620, 150, 25);
        mLabe.setFont(font);
        this.add(mLabe);
		
		logoutBT = new JButton("Logout");
        logoutBT.setBounds(10, 10, 100, 30);
        logoutBT.setFont(font);
		logoutBT.setBackground(Color.RED);
		logoutBT.setForeground(Color.WHITE);
        logoutBT.addActionListener(this);
        this.add(logoutBT);
		
		RegBT = new JButton("REGISTER NEW USER");
        RegBT.setBounds(120, 10, 300, 30);
        RegBT.setFont(font);
		RegBT.setBackground(new Color(33,150,243));
		RegBT.setForeground(Color.BLACK);
        RegBT.addActionListener(this);
        this.add(RegBT);
		
		
		JLabel WelcomeLabe = new JLabel("HOSPITAL MANAGMENT SYSTEM");
        WelcomeLabe.setBounds(60, 100, 500, 25);
        WelcomeLabe.setFont(fontHOMP);
        this.add(WelcomeLabe);
		
		ImageIcon HomeGif= new ImageIcon("./Resources/giphyHome1.gif");
		JLabel HG= new JLabel(HomeGif);
		HG.setBounds(50, 160, 500, 500);
		this.add(HG);

		ImageIcon HomBG = new ImageIcon("./Resources/HOMEPAGE_1100x700.jpg");
		this.setIconImage(new ImageIcon("./Resources/LOGO.jpg").getImage());
		JLabel HOMEPAGEBG = new JLabel(HomBG);
		HOMEPAGEBG.setBounds(0,0,1100,700);
		this.add(HOMEPAGEBG);
		
        this.setVisible(true);

    }

    public void actionPerformed(ActionEvent e) {
        if (PatientManage == e.getSource()) {
			PatientPage patie= new PatientPage(this,patients);
			this.setVisible(false);	
        }
		else if(logoutBT == e.getSource()){
			login.setVisible(true);
			this.dispose();
		}
		else if(DoctorManage == e.getSource()){
			DoctorPage DocPage = new DoctorPage(this,doctors); 
			this.setVisible(false);
		}
		else if(RegBT == e.getSource()){
			RegisterPage reg = new RegisterPage();
		}
		else if(NurseManage == e.getSource()){
			NursePage Nurse = new NursePage(this,nurses);
		}
		else if(RoomManage == e.getSource()){
			ManagementPage manag = new ManagementPage(this);
			this.setVisible(false);
		}
    }
}