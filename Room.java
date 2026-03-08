public class Room {

    int roomId;
    String type;
    double price;
    boolean available;

    public Room(int roomId, String type, double price) {
        this.roomId = roomId;
        this.type = type;
        this.price = price;
        this.available = true;
    }
}