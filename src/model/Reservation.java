package model;

public class Reservation {

    private int bookingId;
    private String name;
    private int people;
    private int tableId;
    private String date;
    private String time;

    public Reservation(
            int bookingId,
            String name,
            int people,
            int tableId,
            String date,
            String time
    ) {

        this.bookingId = bookingId;
        this.name = name;
        this.people = people;
        this.tableId = tableId;
        this.date = date;
        this.time = time;
    }

    public String toFileString() {

        return bookingId + "," +
                name + "," +
                people + "," +
                tableId + "," +
                date + "," +
                time;
    }

    public int getBookingId() {
        return bookingId;
    }

    public String getName() {
        return name;
    }

    public int getPeople() {
        return people;
    }

    public int getTableId() {
        return tableId;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }
}