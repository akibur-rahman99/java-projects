
package Models;
import java.lang.*;

public class Account{

private String userID;
private String accountNumber;
private String accountType;
private double balance;
private String pinNumber;

public Account()
{
}


public Account(String userID,String accountNumber,String accountType,double balance,String pinNumber)

{
	this.userID=userID;
	this.accountNumber=accountNumber;
	this.accountType=accountType;
	this.balance=balance;
	this.pinNumber=pinNumber;
	
}

public void setUserID(String userID)
{
	this.userID=userID;
}

public void setAccountNumber(String accountNumber)
{
	this.accountNumber=accountNumber;
}
public void setAccountType(String accountType)
{
	this.accountType=accountType;
}

public void setBalance(double balance)
{
	this.balance=balance;
}
public void setPinNumber(String pinNumber)
{
	this.pinNumber=pinNumber;
}

public String getUserID()
{
	return this.userID;
}

public String getAccountNumber()
{
	return this.accountNumber;
}
public String getAccountType()
{
	return this.accountType;
}

public double getBalance()
{
	return this.balance;
}
public String getPinNumber()
{
	return this.pinNumber;
}

public String toStringAccount()
{
	String allInfo=this.userID+","+this.accountNumber+","+this.accountType+","+this.balance+","+this.pinNumber+"\n";
	return allInfo;
}
public Account accountTypeData(String allInfo) {
	if(allInfo!=null){
    String[] data = allInfo.split(",");
    Account acObj = new Account();
	acObj.setUserID(data[0]);
    acObj.setAccountNumber(data[1]);
    acObj.setAccountType(data[2]);
    acObj.setBalance(Double.parseDouble(data[3]));
    acObj.setPinNumber(data[4]);
    return acObj;
	}
	return null;
}
}
