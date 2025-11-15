package com.hotel.ui;
import com.hotel.service.HotelService;
import java.time.LocalDate;
import java.util.Scanner;
public class ConsoleUI {
    private final HotelService service;
    private final Scanner sc=new Scanner(System.in);
    public ConsoleUI(HotelService service){this.service=service;}
    public void start(){
        while(true){
            menu();
            String c=sc.nextLine();
            try{
                switch(c){
                    case "1" -> addRoom();
                    case "2" -> service.listRooms();
                    case "3" -> addGuest();
                    case "4" -> service.listGuests();
                    case "5" -> createBooking();
                    case "6" -> service.listBookings();
                    case "7" -> checkIn();
                    case "8" -> checkOut();
                    case "0" -> {return;}
                    default -> System.out.println("Invalid");
                }
            }catch(Exception e){System.out.println("Error: "+e.getMessage());}
        }
    }
    private void menu(){
        System.out.println("1. Add Room\n2. List Rooms\n3. Add Guest\n4. List Guests\n5. Create Booking\n6. List Bookings\n7. Check-In\n8. Check-Out\n0. Exit");
        System.out.print("Choice: ");
    }
    private void addRoom() throws Exception{
        System.out.print("Room Type: ");String t=sc.nextLine();
        System.out.print("Rate: ");double r=Double.parseDouble(sc.nextLine());
        service.addRoom(t,r);
    }
    private void addGuest() throws Exception{
        System.out.print("Name: ");String n=sc.nextLine();
        System.out.print("Phone: ");String p=sc.nextLine();
        System.out.print("Email: ");String e=sc.nextLine();
        service.addGuest(n,p,e);
    }
    private void createBooking() throws Exception{
        System.out.print("Room ID: ");int rid=Integer.parseInt(sc.nextLine());
        System.out.print("Guest ID: ");int gid=Integer.parseInt(sc.nextLine());
        System.out.print("Check-in: ");LocalDate in=LocalDate.parse(sc.nextLine());
        System.out.print("Check-out: ");LocalDate out=LocalDate.parse(sc.nextLine());
        service.createBooking(rid,gid,in,out);
    }
    private void checkIn() throws Exception{
        System.out.print("Booking ID: ");service.checkIn(Integer.parseInt(sc.nextLine()));
    }
    private void checkOut() throws Exception{
        System.out.print("Booking ID: ");int id=Integer.parseInt(sc.nextLine());
        System.out.print("Extras: ");double ex=Double.parseDouble(sc.nextLine());
        System.out.print("Discount: ");double dis=Double.parseDouble(sc.nextLine());
        System.out.print("Method: ");String m=sc.nextLine();
        service.checkOut(id,ex,dis,m);
    }
}