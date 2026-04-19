package com.sunbeam.dmc;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDao {

    
    public Book findById(int bookId) throws SQLException {
        String sql = "SELECT * FROM books WHERE id = ?";
        try (Connection conn = DBUtil.getConnection(); 
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        }
        return null;
    }

   
    public List<Book> findAll() throws SQLException {
        List<Book> list = new ArrayList<>();
        String sql = "SELECT * FROM books";
        try (Connection conn = DBUtil.getConnection(); 
             Statement st = conn.createStatement(); 
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    
    public List<Book> findByNameLike(String name) throws SQLException {
        String sql = "SELECT * FROM books WHERE name LIKE ?";
        return executeSearch(sql, "%" + name + "%");
    }

    
    public List<Book> findByAuthor(String author) throws SQLException {
        String sql = "SELECT * FROM books WHERE author = ?";
        return executeSearch(sql, author);
    }

    
    public List<Book> findBySubject(String subject) throws SQLException {
        String sql = "SELECT * FROM books WHERE subject = ?";
        return executeSearch(sql, subject);
    }

    
    public List<Book> findByPriceBetween(double minPrice, double maxPrice) throws SQLException {
        List<Book> list = new ArrayList<>();
        String sql = "SELECT * FROM books WHERE price BETWEEN ? AND ?";
        try (Connection conn = DBUtil.getConnection(); 
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, minPrice);
            ps.setDouble(2, maxPrice);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        }
        return list;
    }

    
    public int save(Book b) throws SQLException {
        String sql = "INSERT INTO books (id, name, author, subject, price) VALUES (?,?,?,?,?)";
        try (Connection conn = DBUtil.getConnection(); 
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, b.getId());
            ps.setString(2, b.getName());
            ps.setString(3, b.getAuthor());
            ps.setString(4, b.getSubject());
            ps.setDouble(5, b.getPrice());
            return ps.executeUpdate();
        }
    }

    
    public int update(Book b) throws SQLException {
        String sql = "UPDATE books SET name=?, author=?, subject=?, price=? WHERE id=?";
        try (Connection conn = DBUtil.getConnection(); 
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, b.getName());
            ps.setString(2, b.getAuthor());
            ps.setString(3, b.getSubject());
            ps.setDouble(4, b.getPrice());
            ps.setInt(5, b.getId());
            return ps.executeUpdate();
        }
    }

    
    public int deleteById(int bookId) throws SQLException {
        String sql = "DELETE FROM books WHERE id = ?";
        try (Connection conn = DBUtil.getConnection(); 
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            return ps.executeUpdate();
        }
    }

    private Book mapRow(ResultSet rs) throws SQLException {
        return new Book(rs.getInt("id"), rs.getString("name"), 
                        rs.getString("author"), rs.getString("subject"), rs.getDouble("price"));
    }

    private List<Book> executeSearch(String sql, String param) throws SQLException {
        List<Book> list = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection(); 
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, param);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        }
        return list;
    }
}
