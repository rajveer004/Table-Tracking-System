package service;

import java.time.LocalDate;
import java.time.LocalTime;

import model.*;
import util.FileHandler;

import java.io.IOException;
import java.util.*;

public class ReservationService {

    private static final String TABLE_FILE =
            "data/tables.txt";

    private static final String RESERVATION_FILE =
            "data/reservations.txt";

    private static final String WAITLIST_FILE =
            "data/waitlist.txt";

    // GET ALL TABLES
    public List<Table> getAllTables()
            throws IOException {

        List<Table> tables =
                new ArrayList<>();

        List<String> data =
                FileHandler.readFile(TABLE_FILE);

        for (String line : data) {

            String[] parts = line.split(",");

            int id =
                    Integer.parseInt(parts[0]);

            int capacity =
                    Integer.parseInt(parts[1]);

            tables.add(
                    new Table(id, capacity)
            );
        }

        return tables;
    }

    // CHECK TABLE AVAILABILITY
    public boolean isTableAvailable(
            int tableId,
            String date,
            String time
    ) throws IOException {

        List<String> reservations =
                FileHandler.readFile(
                        RESERVATION_FILE
                );

        for (String res : reservations) {

            String[] parts =
                    res.split(",");

            // Skip invalid lines
            if (parts.length < 6) {
                continue;
            }

            int bookedTableId =
                    Integer.parseInt(parts[3]);

            String bookedDate =
                    parts[4];

            String bookedTime =
                    parts[5];

            if (bookedTableId == tableId
                    && bookedDate.equals(date)
                    && bookedTime.equals(time)) {

                return false;
            }
        }

        return true;
    }

    // FIND AVAILABLE TABLE
    public Table findAvailableTable(
            int people,
            String date,
            String time
    ) throws IOException {

        List<Table> tables =
                getAllTables();

        for (Table table : tables) {

            if (table.getCapacity() >= people
                    && isTableAvailable(
                    table.getTableId(),
                    date,
                    time
            )) {

                return table;
            }
        }

        return null;
    }

    // DATE & TIME VALIDATION
    public boolean isValidDateTime(
            String date,
            String time
    ) {

        try {

            // Auto-fix comma
            time = time.replace(",", ":");

            LocalDate bookingDate =
                    LocalDate.parse(date);

            // HH:mm format
            LocalTime bookingTime =
                    LocalTime.parse(time);

            LocalDate currentDate =
                    LocalDate.now();

            LocalTime currentTime =
                    LocalTime.now();

            // Past date
            if (bookingDate.isBefore(currentDate)) {
                return false;
            }

            // Same date but past time
            if (bookingDate.equals(currentDate)
                    && bookingTime.isBefore(currentTime)) {

                return false;
            }

            return true;

        } catch (Exception e) {

            return false;
        }
    }

    // BOOK TABLE
    public String bookTable(
            String name,
            int people,
            String date,
            String time
    ) throws IOException {

        // Auto-fix comma
        time = time.replace(",", ":");

        // Validation
        if (!isValidDateTime(date, time)) {

            return "Invalid or past date/time!";
        }

        Table table =
                findAvailableTable(
                        people,
                        date,
                        time
                );

        // TABLE AVAILABLE
        if (table != null) {

            int bookingId =
                    new Random().nextInt(1000);

            Reservation res =
                    new Reservation(
                            bookingId,
                            name,
                            people,
                            table.getTableId(),
                            date,
                            time
                    );

            FileHandler.writeFile(
                    RESERVATION_FILE,
                    res.toFileString()
            );

            return "Booking Confirmed! Table ID: "
                    + table.getTableId();
        }

        // WAITLIST
        else {

            int waitId =
                    new Random().nextInt(1000);

            String waitData =
                    waitId + "," +
                            name + "," +
                            people + "," +
                            date + "," +
                            time;

            FileHandler.writeFile(
                    WAITLIST_FILE,
                    waitData
            );

            return "No table available. Added to waitlist.";
        }
    }

    // GET ALL RESERVATIONS
    public List<Reservation> getAllReservations()
            throws IOException {

        List<Reservation> list =
                new ArrayList<>();

        List<String> data =
                FileHandler.readFile(
                        RESERVATION_FILE
                );

        for (String line : data) {

            String[] parts =
                    line.split(",");

            if (parts.length < 6) {
                continue;
            }

            int id =
                    Integer.parseInt(parts[0]);

            String name =
                    parts[1];

            int people =
                    Integer.parseInt(parts[2]);

            int tableId =
                    Integer.parseInt(parts[3]);

            String date =
                    parts[4];

            String time =
                    parts[5];

            list.add(
                    new Reservation(
                            id,
                            name,
                            people,
                            tableId,
                            date,
                            time
                    )
            );
        }

        return list;
    }

    // TEST
    public static void main(String[] args)
            throws IOException {

        ReservationService service =
                new ReservationService();

        String result =
                service.bookTable(
                        "Rajveer",
                        4,
                        "2026-04-20",
                        "19:00"
                );

        System.out.println(result);
    }
}