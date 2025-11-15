package com.hotel.service;
import com.hotel.db.Database;
import java.sql.*;
import java.time.LocalDate;
public class HotelService {
    private final Database db;
    public HotelService(Database db){this.db=db;}
    public void addRoom(String type,double rate) throws Exception{
        PreparedStatement ps=db.prep("INSERT INTO rooms(type,rate,status) VALUES (?,?,?)");
        ps.setString(1,type);ps.setDouble(2,rate);ps.setString(3,"AVAILABLE");ps.executeUpdate();
    }
    public void listRooms() throws Exception{
        ResultSet rs=db.conn.createStatement().executeQuery("SELECT * FROM rooms");
        while(rs.next()) System.out.println("ID="+rs.getInt(1)+" | Type="+rs.getString(2)+" | Rate="+rs.getDouble(3)+" | Status="+rs.getString(4));
    }
    public boolean isAvailable(int roomId,LocalDate in,LocalDate out) throws Exception{
        String sql="SELECT * FROM bookings WHERE roomId=? AND status IN ('BOOKED','CHECKED_IN') AND NOT (? >= checkOut OR ? <= checkIn)";
        PreparedStatement ps=db.prep(sql);
        ps.setInt(1,roomId);
        ps.setDate(2,Date.valueOf(in));
        ps.setDate(3,Date.valueOf(out));
        return !ps.executeQuery().next();
    }
    public void addGuest(String name,String phone,String email) throws Exception{
        PreparedStatement ps=db.prep("INSERT INTO guests(name,phone,email) VALUES (?,?,?)");
        ps.setString(1,name);ps.setString(2,phone);ps.setString(3,email);ps.executeUpdate();
    }
    public void listGuests() throws Exception{
        ResultSet rs=db.conn.createStatement().executeQuery("SELECT * FROM guests");
        while(rs.next()) System.out.println("ID="+rs.getInt(1)+" | Name="+rs.getString(2)+" | Phone="+rs.getString(3)+" | Email="+rs.getString(4));
    }
    public void createBooking(int roomId,int guestId,LocalDate in,LocalDate out) throws Exception{
        if(!isAvailable(roomId,in,out)) throw new Exception("Room not available");
        PreparedStatement ps=db.prep("INSERT INTO bookings(roomId,guestId,checkIn,checkOut,status) VALUES (?,?,?,?,?)");
        ps.setInt(1,roomId);ps.setInt(2,guestId);ps.setDate(3,Date.valueOf(in));ps.setDate(4,Date.valueOf(out));ps.setString(5,"BOOKED");ps.executeUpdate();
    }
    public void listBookings() throws Exception{
        ResultSet rs=db.conn.createStatement().executeQuery("SELECT * FROM bookings");
        while(rs.next()) System.out.println("Booking "+rs.getInt(1)+": Room="+rs.getInt(2)+", Guest="+rs.getInt(3)+", "+rs.getDate(4)+" to "+rs.getDate(5)+", Status="+rs.getString(6));
    }
    public void checkIn(int id) throws Exception{ updateBookingStatus(id,"CHECKED_IN"); }
    public void checkOut(int id,double extras,double discount,String method) throws Exception{
        String sql="SELECT b.roomId,b.checkIn,b.checkOut,r.rate FROM bookings b JOIN rooms r ON b.roomId=r.id WHERE b.id=?";
        PreparedStatement ps=db.prep(sql);ps.setInt(1,id);ResultSet rs=ps.executeQuery();
        if(!rs.next()) throw new Exception("Booking missing");
        double rate=rs.getDouble("rate");
        LocalDate cin=rs.getDate("checkIn").toLocalDate();
        LocalDate cout=rs.getDate("checkOut").toLocalDate();
        int nights=Math.max(1,(int)java.time.temporal.ChronoUnit.DAYS.between(cin,cout));
        double total=Math.max(0,nights*rate+extras-discount);
        updateBookingStatus(id,"CHECKED_OUT");
        PreparedStatement pay=db.prep("INSERT INTO payments(bookingId,amount,method,paidAt) VALUES (?,?,?,NOW())");
        pay.setInt(1,id);pay.setDouble(2,total);pay.setString(3,method);pay.executeUpdate();
    }
    private void updateBookingStatus(int id,String status) throws Exception{
        PreparedStatement ps=db.prep("UPDATE bookings SET status=? WHERE id=?");
        ps.setString(1,status);ps.setInt(2,id);ps.executeUpdate();
    }
}