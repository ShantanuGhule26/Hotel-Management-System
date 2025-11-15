package com.hotel.model;
import java.time.LocalDateTime;
public class Payment {
    public int id;
    public int bookingId;
    public double amount;
    public String method;
    public LocalDateTime paidAt;
    public Payment(int id,int bookingId,double amount,String method,LocalDateTime paidAt){
        this.id=id;this.bookingId=bookingId;this.amount=amount;this.method=method;this.paidAt=paidAt;
    }
}