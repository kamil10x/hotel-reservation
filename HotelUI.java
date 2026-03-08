import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class HotelUI extends JFrame {

    Hotel hotel = new Hotel();

    JTable table;
    DefaultTableModel model;

    JComboBox<String> typeSearch;

    public HotelUI(){

        setTitle("Hotel Reservation System");
        setSize(700,450);
        setLayout(new BorderLayout());

        JPanel top = new JPanel();

        top.add(new JLabel("Search Room Type"));

        typeSearch = new JComboBox<>(new String[]{"All","Single","Double","Suite"});
        top.add(typeSearch);

        JButton search = new JButton("Search");
        top.add(search);

        add(top,BorderLayout.NORTH);

        model = new DefaultTableModel();

        model.addColumn("Room ID");
        model.addColumn("Type");
        model.addColumn("Price");
        model.addColumn("Available");

        table = new JTable(model);

        add(new JScrollPane(table),BorderLayout.CENTER);

        JPanel bottom = new JPanel();

        JButton book = new JButton("Book Room");
        JButton cancel = new JButton("Cancel Booking");

        bottom.add(book);
        bottom.add(cancel);

        add(bottom,BorderLayout.SOUTH);

        loadRooms();

        search.addActionListener(e -> searchRoom());
        book.addActionListener(e -> bookRoom());
        cancel.addActionListener(e -> cancelRoom());

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    void loadRooms(){

        model.setRowCount(0);

        for(Room r : hotel.rooms){

            model.addRow(new Object[]{
                    r.roomId,
                    r.type,
                    r.price,
                    r.available
            });
        }
    }

    void searchRoom(){

        String type = typeSearch.getSelectedItem().toString();

        model.setRowCount(0);

        if(type.equals("All")){

            loadRooms();
            return;
        }

        for(Room r : hotel.searchByType(type)){

            model.addRow(new Object[]{
                    r.roomId,
                    r.type,
                    r.price,
                    r.available
            });
        }
    }

    void bookRoom(){

        String roomId = JOptionPane.showInputDialog("Enter Room ID");

        String name = JOptionPane.showInputDialog("Customer Name");
        String phone = JOptionPane.showInputDialog("Phone");

        new PaymentUI(hotel,Integer.parseInt(roomId),name,phone);

        loadRooms();
    }

    void cancelRoom(){

        String id = JOptionPane.showInputDialog("Enter Booking ID");

        boolean c = hotel.cancelBooking(id);

        if(c)
            JOptionPane.showMessageDialog(this,"Booking Cancelled");
        else
            JOptionPane.showMessageDialog(this,"Booking Not Found");

        loadRooms();
    }
}