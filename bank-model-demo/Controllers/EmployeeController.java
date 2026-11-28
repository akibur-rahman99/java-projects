package Controllers;
import java.io.*;
import Models.*;

public class EmployeeController {

   
    public void insertEmployee(Employee employeeObj) {
        Employee[] employees = this.getAllEmployee();

       
        for (int i = 0; i <employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = employeeObj;
                break;
            }
        }

        this.write(employees);
    }

   
    public void updateEmployee(Employee employeeObj) {
        Employee[] employees = this.getAllEmployee();

        for (int i = 0; i <employees.length; i++) {
            if (employees[i]!=null) {
				if(employees[i].getUserID().equals(employeeObj.getUserID()))
				{
                employees[i] = employeeObj;
               
            }
        }
		}
        this.write(employees);
    }
public  void deleteEmployee(String userID)
 {
        Employee employees[] = this.getAllEmployee();

        for (int i = 0; i < employees.length; i++) {
            if (employees[i] != null) {
                if (employees[i].getUserID().equals(userID)) {
                    employees[i] = null;
                }
            }
        }

        this.write(employees);
    }
   
    

   
    public Employee searchEmployee(String userID) {
        Employee[] employees = this.getAllEmployee();

        for (int i=0;i<employees.length;i++) {
            if (employees[i] != null && employees[i].getUserID().equals(userID)) {
                return employees[i];
            }
        }

        return null;
    }

    
    public Employee[] getAllEmployee() {
        String fileName ="Controllers/data/employees.txt";

        FileIO fio = new FileIO();
        String[] values = fio.readFile(fileName);

        Employee[] employees = new Employee[600];
        Employee employeeObj=new Employee();
		for(int i=0;i<values.length;i++){
        if (values != null) 
            {
			if(employees[i]==null){
employees[i]=employeeObj.employeeTypeData(values[i]);				
                }
            }
        }

        return employees;
    }

   
    public void write(Employee[] employees) {
        String[] data = new String[600];

        for (int i = 0; i <employees.length; i++) {
            if (employees[i] != null) {
                data[i] = employees[i].toStringEmployee();
            }
        }

        String fileName =  "Controllers/data/employees.txt";

        FileIO fio = new FileIO();
        fio.writeFile(fileName, data);
    }
}
