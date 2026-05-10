package ui;

import service.ReservationService;
import model.Reservation;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class ViewReservations extends JFrame {

    public ViewReservations() {
        setTitle("All Reservations");
        setSize(600, 400);
        setLocationRelativeTo(null);

        String[] columns = {"ID", "Name", "People", "Table", "Date", "Time"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        JTable table = new JTable(model);

        try {
            ReservationService service = new ReservationService();
            List<Reservation> list = service.getAllReservations();

            for (Reservation r : list) {
                Object[] row = {
                        r.getBookingId(),
                        r.getName(),
                        r.getPeople(),
                        r.getTableId(),
                        r.getDate(),
                        r.getTime()
                };
                model.addRow(row);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error loading data");
        }

        add(new JScrollPane(table));
        setVisible(true);
    }
}