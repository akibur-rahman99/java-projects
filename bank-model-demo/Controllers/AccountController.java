package Controllers;
import java.io.*;
import Models.*;

public class AccountController {

   
    public void insertAccount(Account acObj) {
        Account[] accounts = this.getAllAccount();

       
        for (int i = 0; i <accounts.length; i++) {
            if (accounts[i] == null) {
                accounts[i] = acObj;
                break;
            }
        }

        this.write(accounts);
    }

   
    public void updateAccount(Account acObj) {
        Account[] accounts = this.getAllAccount();

        for (int i = 0; i <accounts.length; i++) {
            if (accounts[i]!=null) {
				if(accounts[i].getUserID().equals(acObj.getUserID()))
				{
                accounts[i] = acObj;
               
            }
        }
		}
        this.write(accounts);
    }
public  void deleteAccount(String userID)
 {
        Account accounts[] = this.getAllAccount();

        for (int i = 0; i <accounts.length; i++) {
            if (accounts[i] != null) {
                if (accounts[i].getUserID().equals(userID)) {
                    accounts[i] = null;
                }
            }
        }

        this.write(accounts);
    }
   
    

   
    public Account searchAccount(String userID) {
        Account[] accounts = this.getAllAccount();

        for (int i=0;i<accounts.length;i++) {
            if (accounts[i] != null && accounts[i].getUserID().equals(userID)) {
                return accounts[i];
            }
        }

        return null;
    }

    
    public Account[] getAllAccount() {
        String fileName ="Controllers/data/accounts.txt";

        FileIO fio = new FileIO();
        String[] values = fio.readFile(fileName);

        Account[] accounts = new Account[600];
        Account acObj=new Account();
		for(int i=0;i<values.length;i++){
        if (values != null) 
            {
			if(accounts[i]==null){
accounts[i]=acObj.accountTypeData(values[i]);				
                }
            }
        }

        return accounts;
    }

   
    public void write(Account[] accounts) {
        String[] data = new String[600];

        for (int i = 0; i <accounts.length; i++) {
            if (accounts[i] != null) {
                data[i] = accounts[i].toStringAccount();
            }
        }

        String fileName =  "Controllers/data/accounts.txt";

        FileIO fio = new FileIO();
        fio.writeFile(fileName, data);
    }
}
