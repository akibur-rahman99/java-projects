package Controllers;
import java.io.*;
import Models.*;

public class ClientController {

   
    public void insertClient(Client clientObj) {
        Client[] clients = this.getAllClient();

       
        for (int i = 0; i < clients.length; i++) {
            if (clients[i] == null) {
                clients[i] = clientObj;
                break;
            }
        }

        this.write(clients);
    }

   
    public void updateClient(Client clientObj) {
        Client[] clients = this.getAllClient();

        for (int i = 0; i < clients.length; i++) {
            if (clients[i]!=null) {
				if(clients[i].getUserID().equals(clientObj.getUserID()))
				{
                clients[i] = clientObj;
               
            }
        }
		}
        this.write(clients);
    }
public  void deleteClient(String userID)
 {
        Client clients[] = this.getAllClient();

        for (int i = 0; i < clients.length; i++) {
            if (clients[i] != null) {
                if (clients[i].getUserID().equals(userID)) {
                    clients[i] = null;
                }
            }
        }

        this.write(clients);
    }
   
    

   
    public Client searchClient(String userID) {
        Client[] clients = this.getAllClient();

        for (int i=0;i<clients.length;i++) {
            if (clients[i] != null && clients[i].getUserID().equals(userID)) {
                return clients[i];
            }
        }

        return null;
    }

    
    public Client[] getAllClient() {
        String fileName ="Controllers/data/clients.txt";

        FileIO fio = new FileIO();
        String[] values = fio.readFile(fileName);

        Client[] clients = new Client[600];
        Client clientObj=new Client();
		for(int i=0;i<values.length;i++){
        if (values != null) 
            {
			if(clients[i]==null){
clients[i]=clientObj.clientTypeData(values[i]);				
                }
            }
        }

        return clients;
    }

   
    public void write(Client[] clients) {
        String[] data = new String[600];

        for (int i = 0; i < clients.length; i++) {
            if (clients[i] != null) {
                data[i] = clients[i].toStringClient();
            }
        }

        String fileName =  "Controllers/data/clients.txt";

        FileIO fio = new FileIO();
        fio.writeFile(fileName, data);
    }
}
