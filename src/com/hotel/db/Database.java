package com.hotel.db;
import java.sql.*;
public class Database {
    private static final String URL="jdbc:mysql://localhost:3306/hotel_db";
    private static final String USER="root";
    private static final String PASS="";
    public Connection conn;
    public void connect() {
        try { conn=DriverManager.getConnection(URL,USER,PASS); }
        catch(Exception e){System.out.println(e.getMessage());}
    }
    public void initialize() {
        try (Statement st=conn.createStatement()) {
            st.execute("CREATE TABLE IF NOT EXISTS rooms (id INT PRIMARY KEY AUTO_INCREMENT,type VARCHAR(20),rate DOUBLE,status VARCHAR(20))");
            st.execute("CREATE TABLE IF NOT EXISTS guests (id INT PRIMARY KEY AUTO_INCREMENT,name VARCHAR(80),phone VARCHAR(20),email VARCHAR(80))");
            st.execute("CREATE TABLE IF NOT EXISTS bookings (id INT PRIMARY KEY AUTO_INCREMENT,roomId INT,guestId INT,checkIn DATE,checkOut DATE,status VARCHAR(20))");
            st.execute("CREATE TABLE IF NOT EXISTS payments (id INT PRIMARY KEY AUTO_INCREMENT,bookingId INT,amount DOUBLE,method VARCHAR(20),paidAt DATETIME)");
        } catch(Exception e){}
    }
    public PreparedStatement prep(String sql) throws SQLException {
        return conn.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS);
    }
    public void close(){try{if(conn!=null)conn.close();}catch(Exception e){}}
}