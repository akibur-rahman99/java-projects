import java.util.ArrayList;
import java.util.HashMap;

public class StudentManagementSystem {
    public static ArrayList<Student> students = new ArrayList<>();
    public static HashMap<String, String> users = new HashMap<>();

    static {
        // Default admin user
        users.put("admin", "1234");
    }
}

