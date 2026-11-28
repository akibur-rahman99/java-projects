package Controllers;
import java.io.*;
import Models.*;

public class AdminController {

   
    public void insertAdmin(Admin adminObj) {
        Admin[] admins = this.getAllAdmin();

       
        for (int i = 0; i < admins.length; i++) {
            if (admins[i] == null) {
                admins[i] = adminObj;
                break;
            }
        }

        this.write(admins);
    }

   
    public void updateAdmin(Admin adminObj) {
        Admin[] admins = this.getAllAdmin();

        for (int i = 0; i < admins.length; i++) {
            if (admins[i]!=null) {
				if(admins[i].getUserID().equals(adminObj.getUserID()))
				{
                admins[i] = adminObj;
               
            }
        }
		}
        this.write(admins);
    }
public  void deleteAdmin(String userID)
 {
        Admin admins[] = this.getAllAdmin();

        for (int i = 0; i < admins.length; i++) {
            if (admins[i] != null) {
                if (admins[i].getUserID().equals(userID)) {
                    admins[i] = null;
                }
            }
        }

        this.write(admins);
    }
   
    

   
    public Admin searchAdmin(String userID) {
        Admin[] admins = this.getAllAdmin();

        for (int i=0;i<admins.length;i++) {
            if (admins[i] != null && admins[i].getUserID().equals(userID)) {
                return admins[i];
            }
        }

        return null;
    }

    
    public Admin[] getAllAdmin() {
        String fileName ="Controllers/data/admins.txt";

        FileIO fio = new FileIO();
        String[] values = fio.readFile(fileName);

        Admin[] admins = new Admin[600];
        Admin adminObj=new Admin();
		for(int i=0;i<values.length;i++){
        if (values != null) 
            {
			if(admins[i]==null){
admins[i]=adminObj.adminTypeData(values[i]);				
                }
            }
        }

        return admins;
    }

   
    public void write(Admin[] admins) {
        String[] data = new String[600];

        for (int i = 0; i < admins.length; i++) {
            if (admins[i] != null) {
                data[i] = admins[i].toStringAdmin();
            }
        }

        String fileName =  "Controllers/data/admins.txt";

        FileIO fio = new FileIO();
        fio.writeFile(fileName, data);
    }
}
