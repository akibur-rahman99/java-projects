import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class WelcomePage extends JFrame {
    private JButton loginButton, signupButton;
    private JLabel welcomeLabel;
    private String title="Welcome to Student Management System     ";
    private int titlePosition=0;
    private Timer scrollTimer;

    public WelcomePage() 
	{	setTitle("Student Management System");
        setSize(861,404);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel background = new JLabel(new ImageIcon("BG 2.jpg"));
        background.setLayout(new BorderLayout());
        add(background);

        welcomeLabel=new JLabel("  ", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial",Font.BOLD|Font.ITALIC,35));
        welcomeLabel.setForeground(Color.YELLOW);
        welcomeLabel.setPreferredSize(new Dimension(861,50));
        background.add(welcomeLabel,BorderLayout.CENTER);

        JPanel buttonPanel=new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new FlowLayout());

        loginButton=new JButton("Login");
        loginButton.setPreferredSize(new Dimension(150,50));
        loginButton.setBackground(Color.GREEN);
        loginButton.setForeground(Color.WHITE);
        buttonPanel.add(loginButton);

        signupButton=new JButton("Signup");
        signupButton.setPreferredSize(new Dimension(150,50));
        signupButton.setBackground(Color.BLUE);
        signupButton.setForeground(Color.WHITE);
        buttonPanel.add(signupButton);

        background.add(buttonPanel,BorderLayout.SOUTH);

        loginButton.addMouseListener(new MouseAdapter() 
		{Color originalColor=loginButton.getBackground();

            @Override
            public void mouseEntered(MouseEvent e) 
			{loginButton.setBackground(Color.DARK_GRAY);}

            @Override
            public void mouseExited(MouseEvent e)
			{loginButton.setBackground(originalColor);}
        });

        signupButton.addMouseListener(new MouseAdapter() {
            Color originalColor=signupButton.getBackground();

            @Override
            public void mouseEntered(MouseEvent e) {
                signupButton.setBackground(Color.ORANGE);
            }

            @Override
            public void mouseExited(MouseEvent e) 
			{signupButton.setBackground(originalColor);}
        });

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) 
			{LoginFrame loginFrame = new LoginFrame();
                loginFrame.setVisible(true);
                dispose();}
        });

        signupButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) 
			{JOptionPane.showMessageDialog(WelcomePage.this, "'Nafiz Iqbal Tanmoy' was supposed to do this task.", "Notification", JOptionPane.INFORMATION_MESSAGE);}
        });

        scrollTimer=new Timer(200,new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) 
			{scrollTitle();}
        });
        scrollTimer.start();
        setVisible(true);
    }
    private void scrollTitle() {
        titlePosition++;
        if (titlePosition>title.length()) {
            titlePosition=0;
        }
        String scrolledTitle=title.substring(titlePosition) + "             " + title.substring(0, titlePosition);
        welcomeLabel.setText(scrolledTitle);
    }

    public static void main(String[]args)
	{new WelcomePage();}
}
