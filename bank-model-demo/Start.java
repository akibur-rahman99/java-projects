
import java.lang.*;

import Models.*;
import Controllers.*;
import View.*;


public class Start {
    public static void main(String[] args) {
        User userObj= new User();
        Admin adminObj=new Admin();
		
		Employee emObj=new Employee();
		Account acObj=new Account();
		Transaction tsObj=new Transaction();
		Client ctObj=new Client();
		
		
		
		
		BankLogin bl=new BankLogin();
	
		bl.setVisible(false);
		
		ClientFrame cf=new ClientFrame();
		cf.setVisible(false);
		
		 ClientFrame frame = new ClientFrame();
        frame.setVisible(false);
		
		AccountSignUp asu=new AccountSignUp();
		asu.setVisible(false);
		
		TransactionFrame tf=new TransactionFrame();
		tf.setVisible(false);
    
	AdminFrame af=new AdminFrame();
	af.setVisible(false);
	
	EmployeeFrame ef=new EmployeeFrame();
	ef.setVisible(true);
		FileIO fio=new FileIO();
		
		
		UserController userController = new UserController();
       
        User newUser = new User("uttam",1,"24-56162-1","1234","batman");

       
        userController.insertUser(newUser);
		
		User u3=userController.searchUser("uttam");
		if(u3!=null)
		{
			System.out.println(u3.toStringUser());
		}
		
		
		
		newUser.setPhoneNumber("000000");
		userController.updateUser(newUser);
		newUser=userController.searchUser("uttam");
		if(newUser!=null)
		{
			System.out.println("Update user:"+newUser.toStringUser());
		}
		
		try{
			
			EmployeeController e=new EmployeeController();
			Employee em=new Employee("6","sangakara","male",43,"sanga@","pp","srilanka",3,"tt","yy","56","77",7890,"88");
			e.insertEmployee(em);
			
			AccountController ac=new AccountController();
			Account a=new Account("22","34567","savings",45000,"34536");
			ac.insertAccount(a);
			
		a.setPinNumber("12121");
		ac.updateAccount(a);
		
		AdminController adminController = new AdminController();
       
        Admin x = new Admin("18","virat","male",37,"goat.com","000","delhi",2,"an","anushka","admin");

       
        adminController.insertAdmin(x);
			
	x.setPhoneNumber("6767");
	adminController.updateAdmin(x);
	
	x=adminController.searchAdmin("18");
	if(x!=null)
	{
		System.out.println("virat kohli updated his profile:  "+x.toStringAdmin());
	}
	
	
ClientController c=new ClientController();
Client cc=new Client("7","thala","male",43,"cool","7777","bihar",1,"sakshi","wc","client","4433","64646","74747");
c.insertClient(cc);

ClientController c1=new ClientController();

cc=c.searchClient("7");
if(cc!=null)
{
System.out.println("Dhoni finishes off in style:  "+cc.toStringClient());	
}

cc.setPhoneNumber("phone number updated");
c.updateClient(cc);

	
	}
		
		catch(Exception e)
		{
			e.printStackTrace();
		}
			
		
	}
}
