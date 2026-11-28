package Controllers;
import java.io.*;
import Models.*;

public class UserController {

   
    public void insertUser(User userObj) {
        User[] users = this.getAllUser();

       
        for (int i = 0; i < users.length; i++) {
            if (users[i] == null) {
                users[i] = userObj;
                break;
            }
        }

        this.write(users);
    }

   
    public void updateUser(User userObj) {
        User[] users = this.getAllUser();

        for (int i = 0; i < users.length; i++) {
            if (users[i] != null && users[i].getUserID().equals(userObj.getUserID())) {
                users[i] = userObj;
                break;
            }
        }

        this.write(users);
    }

   
    public void deleteUser(String userID) {
        User[] users = this.getAllUser();

        for (int i = 0; i < users.length; i++) {
            if (users[i] != null && users[i].getUserID().equals(userID)) {
                users[i] = null;
                break;
            }
        }

        this.write(users);
    }

   
    public User searchUser(String userID) {
        User[] users = this.getAllUser();

        for (User user : users) {
            if (user != null && user.getUserID().equals(userID)) {
                return user;
            }
        }

        return null;
    }

    
    public User[] getAllUser() {
        String fileName ="Controllers/data/users.txt";

        FileIO fio = new FileIO();
        String[] values = fio.readFile(fileName);

        User[] users = new User[600];
        
        if (values != null) {
            for (int i = 0; i < values.length; i++) {
                if (values[i] != null && users[i] == null) {
                    users[i] = new User().userTypeData(values[i]);
                }
            }
        }

        return users;
    }

   
    public void write(User[] users) {
        String[] data = new String[600];

        for (int i = 0; i < users.length; i++) {
            if (users[i] != null) {
                data[i] = users[i].toStringUser();
            }
        }

        String fileName =  "Controllers/data/users.txt";

        FileIO fio = new FileIO();
        fio.writeFile(fileName, data);
    }
}
