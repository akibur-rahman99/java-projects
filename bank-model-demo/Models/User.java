package Models;
import java.lang.*;

public class User{
protected String userID;	
protected String name;	
protected String gender;
protected int age;
protected String email;
protected int role;
protected String phoneNumber;
protected String address;	
protected String password;
protected String passChangeKey;


public User()
{
}

public User(String userID,int role,String phoneNumber,String password,String passChangeKey)
{
	this.userID=userID;
	this.role=role;
	this.phoneNumber=phoneNumber;
	this.password=password;
	this.passChangeKey=passChangeKey;
}

public void setUserID(String userID)
	{
		this.userID=userID;
	}
	
public void setName(String name)
	{
		this.name=name;
	}

public void setGender(String gender)
	{
		this.gender=gender;
	}
	public void setAge(int age)
	{
		this.age=age;
	}

public void setEmail(String email)
	{
		this.email=email;
	}	

public void setPhoneNumber(String phoneNumber)
	{
		this.phoneNumber=phoneNumber;
	}
public void setAddress(String address)
	{
		this.address=address;
	}

public void setRole(int role)
{
this.role=role;
}

public void setPassword(String password)
{
this.password=password;
}
	

public void setPassChangeKey(String passChangeKey)
{
	this.passChangeKey=passChangeKey;
}



public String getUserID()
	{
		return this.userID;
	}	
	
	public String getName()
	{
		return this.name;
	}
	
	public String getGender()
	{
		return this.gender;
	}
	
	public int getAge()
	{
		return this.age;
	}
	
	public String getEmail()
	{
		return this.email;
	}
	
	public String getPhoneNumber()
	{
		return this.phoneNumber;
	}
	
	public String getAddress()
	{
		return this.address;
	}
	
	public int getRole()
	{
		return this.role;
	}

	
	public String getPassword()
	{
		return this.password;
	}
	
	public String getPassChangeKey()
	{
		return this.passChangeKey;
		
	}
	

	public String toStringUser()
{
		String allInfo=this.userID+","+this.role+","+this.phoneNumber+","+this.password+","+this.passChangeKey+"\n";
		return allInfo;
}
	
public User userTypeData(String allInfo)
	{
		String data[]=allInfo.split(",");
 User userObj = new User();
    userObj.setUserID(data[0]);
    userObj.setRole(Integer.parseInt(data[1]));  
    userObj.setPhoneNumber(data[2]);
    userObj.setPassword(data[3]);
    userObj.setPassChangeKey(data[4]);

    return userObj;
		

	}
	
	
	
	
}
	
	

