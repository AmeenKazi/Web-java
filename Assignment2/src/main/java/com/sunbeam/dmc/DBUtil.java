package com.sunbeam.dmc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
	 public static final String DB_URL = "jdbc:mysql://localhost:3306/dmc";
	    public static final String DB_USER = "root";
	    public static final String DB_PASSWD = "Jay@2003";

    public static Connection getConnection() throws SQLException {
    	return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWD);    }
}
