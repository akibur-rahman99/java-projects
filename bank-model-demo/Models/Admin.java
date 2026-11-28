package Models;
import java.lang.*;

public class Admin extends User {
    private String adminType;

    public Admin() {
        super();
    }

    public Admin(String userID, String name, String gender, int age, String email, String phoneNumber, String address, int role, String password,String passChangeKey ,String adminType) {
        super(userID, role, phoneNumber, password,passChangeKey); 
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.email = email;
        this.address = address;
        this.adminType = adminType;
    }

    public void setAdminType(String adminType) {
        this.adminType = adminType;
    }

    public String getAdminType() {
        return this.adminType;
    }

    public String toStringAdmin() {
     
	 String allInfo=this.userID + "," + this.name + "," + this.gender + "," + this.age + "," + this.email + "," + this.phoneNumber + "," + this.address + ","+this.passChangeKey+"," + this.adminType + "\n";
	 
	 return allInfo;
    }
	

    public Admin adminTypeData(String allInfo) {
		
   

if(allInfo!=null){
        String data[] = allInfo.split(",");
		 
        Admin adminObj = new Admin();
        adminObj.setUserID(data[0]);
        adminObj.setName(data[1]);
        adminObj.setGender(data[2]);
        adminObj.setAge(Integer.parseInt(data[3]));
        adminObj.setEmail(data[4]);
        adminObj.setPhoneNumber(data[5]);
        adminObj.setAddress(data[6]);
	adminObj.setPassChangeKey(data[7]);
        adminObj.setAdminType(data[8]);
return adminObj;
        
}
	

return null;

	}
	   
}
