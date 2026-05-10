package ui;

import javax.swing.*;

public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("TableTrek - Table Reservation System");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton bookBtn = new JButton("Book Table");

        bookBtn.addActionListener(e -> {
            new BookingForm();
        });

        add(bookBtn);
        setLayout(null);

        bookBtn.setBounds(120, 100, 150, 40);

        setVisible(true);

        JButton viewBtn = new JButton("View Reservations");

        viewBtn.setBounds(120, 160, 150, 40);

        viewBtn.addActionListener(e -> {
            new ViewReservations();
        });

        add(viewBtn);
    }

    public static void main(String[] args) {
        new MainFrame();
    }
}