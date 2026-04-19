package com.sunbeam.dmc;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UserDao {
    public int save(User u) throws SQLException {
        String sql = "INSERT INTO users (id, name, passwd, email, addr, birth, role) VALUES (?,?,?,?,?,?,?)";
        try (Connection conn = DBUtil.getConnection(); 
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, u.getId());
            ps.setString(2, u.getName());
            ps.setString(3, u.getPasswd());
            ps.setString(4, u.getEmail());
            ps.setString(5, u.getAddr());
            ps.setDate(6, u.getBirth());
            ps.setString(7, u.getRole());
            return ps.executeUpdate();
        }
    }
}
