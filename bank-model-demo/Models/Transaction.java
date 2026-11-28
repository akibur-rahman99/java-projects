
package Models;
import java.lang.*;


public class Transaction{

private String transactionID;	
private String accountNumber;
private String transactionType;
private double amount;
private String pinNumber;
private String date;

public Transaction()
{
}

public Transaction(String transactionID,String accountNumber,String transactionType,double amount,String pinNumber,String date)
{
	this.transactionID=transactionID;
	this.accountNumber=accountNumber;
	this.transactionType=transactionType;
	this.amount=amount;
	this.pinNumber=pinNumber;
	this.date=date;
}

public void setTransactionID(String transactionID)
{
	this.transactionID=transactionID;
}

public void setAccountNumber(String accountNumber)
{
	this.accountNumber=accountNumber;
}
public void setTransactionType(String transactionType)
{
	this.transactionType=transactionType;
}
public void setAmount(double amount)
{
	this.amount=amount;
}


public void setPinNumber(String pinNumber)
{
	this.pinNumber=pinNumber;
}


public void setDate(String Date)
{
	this.date=date;
}
public  String getTransactionID()
{
	return this.transactionID;
	
}

public String getAccountNumber()
{
	return this.accountNumber;
	
}

public String getTransactionType()
{
	return this.transactionType;
}
public double getAmount()
{
	return this.amount;
}


public String getPinNumber()
{
	return this.pinNumber;
	
}



public String getDate()
{
	return this.date;
	
}

public double deposit(double balance, double depositAmount) {      
        if (depositAmount > 0) {
            balance += depositAmount; 
            this.amount = depositAmount; 
            this.transactionType = "Deposit"; 
        }
        return balance;
    }

 public double withdraw(double balance, double withdrawalAmount) {
        
        if (withdrawalAmount > 0 && withdrawalAmount <= balance) {
            balance -= withdrawalAmount; 
            this.amount = withdrawalAmount; 
            this.transactionType = "Withdrawal"; 
        }
        return balance;
    }

    
   

public String toStringTransaction()
{
String allInfo=this.transactionID+","+this.accountNumber+","+this.transactionType+","+this.amount+","+this.date+","+this.pinNumber+"\n";
	return allInfo;
}

public  Transaction TransactionTypeData(String allInfo)
{
	if(allInfo!=null){
	String data[]=allInfo.split(",");
	 Transaction tsObj=new  Transaction();
	 tsObj.setTransactionID(data[0]);
	 tsObj.setAccountNumber(data[1]);
	 tsObj.setTransactionType(data[2]);
	 tsObj.setAmount(Double.parseDouble(data[3]));
	 tsObj.setDate(data[4]);
	 tsObj.setPinNumber(data[5]);
	return tsObj;}
	return null;
}
}
