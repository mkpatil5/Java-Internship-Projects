import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class LoginSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Dummy user database
        Map<String, String> users = new HashMap<>();
        users.put("admin", "12345");
        users.put("rahul", "pass@123");
        users.put("user", "user123");

        System.out.println("=== Login System ===");

        System.out.print("Enter username: ");
        String username = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        if (users.containsKey(username) && users.get(username).equals(password)) {
            System.out.println("Login successful! Welcome, " + username);
        } else {
            System.out.println("Login failed! Invalid username or password.");
        }

        sc.close();
    }
}

