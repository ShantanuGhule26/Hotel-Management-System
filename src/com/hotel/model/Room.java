package com.hotel.model;
public class Room {
    public int id;
    public String type;
    public double rate;
    public String status;
    public Room(int id,String type,double rate,String status){
        this.id=id;this.type=type;this.rate=rate;this.status=status;
    }
}