package com.hotel;
import com.hotel.db.Database;
import com.hotel.service.HotelService;
import com.hotel.ui.ConsoleUI;
public class Main {
    public static void main(String[] args) {
        Database db = new Database();
        db.connect();
        db.initialize();
        HotelService service = new HotelService(db);
        ConsoleUI ui = new ConsoleUI(service);
        ui.start();
        db.close();
    }
}