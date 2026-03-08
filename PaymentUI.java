import javax.swing.*;
import java.awt.*;
import java.util.Date;

public class PaymentUI extends JFrame {

    Hotel hotel;
    int roomId;
    String name;
    String phone;

    JSpinner checkIn;
    JSpinner checkOut;

    public PaymentUI(Hotel hotel,int roomId,String name,String phone){

        this.hotel = hotel;
        this.roomId = roomId;
        this.name = name;
        this.phone = phone;

        setTitle("Payment");
        setSize(350,250);
        setLayout(new GridLayout(6,1));

        add(new JLabel("Select Dates",SwingConstants.CENTER));

        // CHECK-IN DATE
        checkIn = new JSpinner(new SpinnerDateModel());
        checkIn.setEditor(new JSpinner.DateEditor(checkIn,"yyyy-MM-dd"));
        add(new JLabel("Check-In Date"));
        add(checkIn);

        // CHECK-OUT DATE
        checkOut = new JSpinner(new SpinnerDateModel());
        checkOut.setEditor(new JSpinner.DateEditor(checkOut,"yyyy-MM-dd"));
        add(new JLabel("Check-Out Date"));
        add(checkOut);

        JButton pay = new JButton("Pay Now");
        add(pay);

        pay.addActionListener(e -> processPayment());

        setVisible(true);
    }

    void processPayment(){

        Customer c = new Customer(1,name,phone);

        String bookingId = hotel.bookRoom(c,roomId);

        JOptionPane.showMessageDialog(this,
                "Payment Successful\nBooking ID: "+bookingId);

        dispose();
    }
}