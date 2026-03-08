import java.time.LocalDate;

public class Reservation {

    String bookingId;
    Customer customer;
    Room room;
    LocalDate checkIn;
    LocalDate checkOut;

    public Reservation(String bookingId, Customer customer, Room room,
    LocalDate checkIn, LocalDate checkOut) {

        this.bookingId = bookingId;
        this.customer = customer;
        this.room = room;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }
}