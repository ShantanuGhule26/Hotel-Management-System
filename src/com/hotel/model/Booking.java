package com.hotel.model;
import java.time.LocalDate;
public class Booking {
    public int id;
    public int roomId;
    public int guestId;
    public LocalDate checkIn;
    public LocalDate checkOut;
    public String status;
    public Booking(int id,int roomId,int guestId,LocalDate in,LocalDate out,String status){
        this.id=id;this.roomId=roomId;this.guestId=guestId;this.checkIn=in;this.checkOut=out;this.status=status;
    }
}