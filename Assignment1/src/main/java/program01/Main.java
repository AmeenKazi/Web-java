package program01;

import java.sql.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        User user = new User();

        // Testing 1: Display
        System.out.println("--- Current Users ---");
        user.displayAllUsers();

        // Testing 2: Insert
        System.out.println("\n--- Add New User ---");
        System.out.print("Name: "); String name = sc.next();
        System.out.print("Pass: "); String pass = sc.next();
        System.out.print("Email: "); String email = sc.next();
        System.out.print("Addr: "); String addr = sc.next();
        System.out.print("Role: "); String role = sc.next();
        System.out.print("Birth (yyyy-MM-dd): "); String dobStr = sc.next();
        
        // Hint Implementation: Convert String to java.sql.Date
        Date dob = Date.valueOf(dobStr);
        user.insertUser(name, pass, email, addr, role, dob);

        // Testing 3: Update Password
        System.out.print("\nEnter User ID to change password: ");
        int updateId = sc.nextInt();
        System.out.print("Enter New Password: ");
        String newPass = sc.next();
        user.changePassword(updateId, newPass);

        // Testing 4: Delete
        System.out.print("\nEnter User ID to delete: ");
        int delId = sc.nextInt();
        user.deleteUser(delId);

        // Final Display
        System.out.println("\n--- Final User List ---");
        user.displayAllUsers();
        
        sc.close();
    }
}
