package program01;

import java.sql.*;

public class User  {

    // 1. Display all users
    public void displayAllUsers() {
        String sql = "SELECT * FROM users";
        try (Connection conn = dbutil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") + ", Name: " + rs.getString("name") + 
                                   ", Role: " + rs.getString("role") + ", DOB: " + rs.getDate("birth"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 2. Insert new user (Includes String to Date conversion logic)
    public void insertUser(String name, String pass, String email, String addr, String role, Date birth) {
        String sql = "INSERT INTO users (name, password, email, address, role, birth) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = dbutil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, name);
            pstmt.setString(2, pass);
            pstmt.setString(3, email);
            pstmt.setString(4, addr);
            pstmt.setString(5, role);
            pstmt.setDate(6, birth); // Using java.sql.Date
            
            int count = pstmt.executeUpdate();
            System.out.println("User inserted successfully! Rows affected: " + count);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 3. Change password for given user id
    public void changePassword(int id, String newPass) {
        String sql = "UPDATE users SET password = ? WHERE id = ?";
        try (Connection conn = dbutil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, newPass);
            pstmt.setInt(2, id);
            
            int count = pstmt.executeUpdate();
            System.out.println("Password updated! Rows affected: " + count);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 4. Delete user with given id
    public void deleteUser(int id) {
        String sql = "DELETE FROM users WHERE id = ?";
        try (Connection conn = dbutil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            int count = pstmt.executeUpdate();
            System.out.println("User deleted! Rows affected: " + count);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
