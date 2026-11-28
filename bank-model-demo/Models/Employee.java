package Models;
import java.lang.*;

public class Employee extends User{
	
private String post;
private double salary;
private String employeeType;
private String joinDate;
public Employee()
{
	super();
}
public Employee(String userID, String name, String gender, int age, String email, String phoneNumber, String address, int role, String password,String passChangeKey, String employeeType,String post,double salary,String joinDate)
	
	{
		super(userID, role, phoneNumber, password,passChangeKey); 
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.email = email;
        this.address = address;
		this.employeeType=employeeType;
		this.post=post;
		this.salary=salary;
		this.joinDate=joinDate;
	}
	
public void setEmployeeType(String employeeType)
{
	this.employeeType=employeeType;
}



public void setPost(String post)
{
	this.post=post;
}

public void setSalary(double salary)
{
	this.salary=salary;
}

public void setJoinDate(String joinDate)
{
	this.joinDate=joinDate;
}



public String getEmployeeType()
{
	return this.employeeType;
}

public String getPost(String post)
{
	return this.post;
	
}

public double getSalary()
{
	return this.salary;
}

public String getJoinDate()
{
	return this.joinDate;
}



public String toStringEmployee() {
     
String allInfo=this.userID + "," + this.name + "," + this.gender + "," + this.age + "," + this.email + "," + this.phoneNumber + "," + this.address + ","+this.employeeType+","+this.post+","+this.salary+","+this.joinDate+"\n";
	 
	 return allInfo;
    }	
	
	public Employee employeeTypeData(String allInfo) {
		if(allInfo!=null){
        String data[] = allInfo.split(",");
        Employee emObj = new Employee();
    emObj.setUserID(data[0]);
    emObj.setName(data[1]);
    emObj.setGender(data[2]);
    emObj.setAge(Integer.parseInt(data[3]));
    emObj.setEmail(data[4]);
    emObj.setPhoneNumber(data[5]);
    emObj.setAddress(data[6]);
    emObj.setEmployeeType(data[7]);
    emObj.setPost(data[8]);
    emObj.setSalary(Double.parseDouble(data[9]));
    emObj.setJoinDate(data[10]);
		
		return emObj;
		}
		return null;
	}
	
	
	
}
	