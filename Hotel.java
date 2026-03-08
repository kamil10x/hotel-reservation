import java.util.*;
import java.io.*;

public class Hotel {

    ArrayList<Room> rooms = new ArrayList<>();
    ArrayList<Reservation> reservations = new ArrayList<>();

    public Hotel() {

        rooms.add(new Room(101,"Single",2000));
        rooms.add(new Room(102,"Double",3500));
        rooms.add(new Room(103,"Suite",5000));
    }
    public ArrayList<Room> searchByType(String type){

        ArrayList<Room> result = new ArrayList<>();

        for(Room r : rooms){

            if(r.type.equalsIgnoreCase(type) && r.available)
                result.add(r);
        }

        return result;
    }

    public Room getRoom(int id) {

        for(Room r : rooms)
            if(r.roomId == id)
                return r;

        return null;
    }

    public String generateBookingId() {

        Random r = new Random();
        return "B" + (1000 + r.nextInt(9000));
    }

    public String bookRoom(Customer c,int roomId) {

        Room room = getRoom(roomId);

        if(room == null || !room.available)
            return "Room Not Available";

        room.available = false;

        String bookingId = generateBookingId();

        Reservation res = new Reservation(
                bookingId,
                c,
                room,
                java.time.LocalDate.now(),
                java.time.LocalDate.now().plusDays(2)
        );

        reservations.add(res);

        saveReservation(res);

        return bookingId;
    }

    public boolean cancelBooking(String bookingId) {

        for(Reservation r : reservations) {

            if(r.bookingId.equals(bookingId)) {

                r.room.available = true;
                reservations.remove(r);

                return true;
            }
        }

        return false;
    }
    

    void saveReservation(Reservation r) {

        try {

            FileWriter fw = new FileWriter("bookings.txt",true);

            fw.write(
                    r.bookingId + "," +
                    r.customer.name + "," +
                    r.room.roomId + "\n"
            );

            fw.close();

        } catch(Exception e) {
            System.out.println("File Error");
        }
    }
}