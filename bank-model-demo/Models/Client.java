package Models;

import java.lang.*;

public class Client extends User{

private String transactionID;
private String clientType;
private String accountNumber;
private String pinNumber;

public Client()
{
super();
}
public Client(String userID, String name, String gender, int age, String email, String phoneNumber, String address, int role, String password,String passChangeKey, String clientType,String transactionID,String accountNumber,String pinNumber)	

{
super(userID, role, phoneNumber, password,passChangeKey); 
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.email = email;
        this.address = address;
        this.clientType =clientType;	
	this.transactionID=transactionID;
	this.accountNumber=accountNumber;
	this.pinNumber=pinNumber;
	
}
 public void setClientType(String clientType) {
        this.clientType= clientType;
    }
	
	public void setTransactionID(String transactionID)
	{
		this.transactionID=transactionID;
	}
	
public void setAccountNumber(String accountNumber)
{
this.accountNumber=accountNumber;
}

public void setPinNumber(String pinNumber)
{
this.pinNumber=pinNumber;
}
	

public String getClientType()
{
return this.clientType;
}
public String getTransactionID()
{
return this.transactionID;
}	
public String getAccountNumber()
{
	return this.accountNumber;
}
public String getPinNumber()
{
	return this.pinNumber;
}


	
public String toStringClient() {
     
String allInfo=this.userID + "," + this.name + "," + this.gender + "," + this.age + "," + this.email + "," + this.phoneNumber + "," + this.address + "," + this.clientType+","+this.transactionID+","+this.accountNumber+"\n";
	 
return allInfo;
  }	
	
	
	
    public Client clientTypeData(String allInfo) 
	{
		if(allInfo!=null){
        String data[] = allInfo.split(",");
    
   Client ctObj= new Client();
    ctObj.setUserID(data[0]);
  ctObj.setName(data[1]);
  ctObj.setGender(data[2]);
  ctObj.setAge(Integer.parseInt(data[3]));
  ctObj.setEmail(data[4]);
  ctObj.setPhoneNumber(data[5]);
  ctObj.setAddress(data[6]);
  ctObj.setClientType(data[7]);
  ctObj.setTransactionID(data[8]);
  ctObj.setAccountNumber(data[9]);
 
		
        return ctObj;
	}
  return null;
  
 }
 
}