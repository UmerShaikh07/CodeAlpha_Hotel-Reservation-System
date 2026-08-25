package hotelbooking;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class HotelManager {

    private final List<Room> rooms;
    private final List<Booking> bookings;
    private final String bookingFile = "bookings.txt";

    public HotelManager() {

        rooms = new ArrayList<>();
        bookings = new ArrayList<>();

        createRooms();
        loadBookings();
    }

    private void createRooms() {

        rooms.add(new Room(101, "Standard", 3000));
        rooms.add(new Room(102, "Standard", 3000));
        rooms.add(new Room(103, "Standard", 3000));

        rooms.add(new Room(201, "Deluxe", 5000));
        rooms.add(new Room(202, "Deluxe", 5000));

        rooms.add(new Room(301, "Suite", 8000));
        rooms.add(new Room(302, "Suite", 8000));
    }

    public List<Room> searchRooms(String roomType) {

        List<Room> result = new ArrayList<>();

        for (Room room : rooms) {

            if (room.isAvailable()
                    && (roomType.equals("All")
                    || room.getRoomType().equalsIgnoreCase(roomType))) {

                result.add(room);
            }
        }

        return result;
    }

    public Room findRoom(int roomNumber) {

        for (Room room : rooms) {

            if (room.getRoomNumber() == roomNumber) {
                return room;
            }
        }

        return null;
    }

    public Booking bookRoom(
            String guestName,
            String phone,
            int roomNumber,
            String checkIn,
            String checkOut,
            int nights,
            double amount,
            String paymentMethod,
            String paymentStatus) {

        Room room = findRoom(roomNumber);

        if (room == null) {
            throw new IllegalArgumentException("Room not found.");
        }

        if (!room.isAvailable()) {
            throw new IllegalStateException(
                    "This room is already booked."
            );
        }

        String bookingId =
                "BK-" + System.currentTimeMillis();

        Booking booking = new Booking(
                bookingId,
                guestName,
                phone,
                room.getRoomNumber(),
                room.getRoomType(),
                checkIn,
                checkOut,
                nights,
                amount,
                paymentMethod,
                paymentStatus
        );

        room.setAvailable(false);

        bookings.add(booking);

        saveBooking(booking);

        return booking;
    }

    public boolean cancelBooking(String bookingId) {

        Booking booking = findBooking(bookingId);

        if (booking == null) {
            return false;
        }

        Room room = findRoom(
                booking.getRoomNumber()
        );

        if (room != null) {
            room.setAvailable(true);
        }

        bookings.remove(booking);

        saveAllBookings();

        return true;
    }

    public Booking findBooking(String bookingId) {

        for (Booking booking : bookings) {

            if (booking.getBookingId()
                    .equalsIgnoreCase(bookingId)) {

                return booking;
            }
        }

        return null;
    }

    private void saveBooking(Booking booking) {

        try (FileWriter writer =
                     new FileWriter(bookingFile, true)) {

            writer.write(booking.toString());
            writer.write(System.lineSeparator());

        } catch (IOException e) {

            throw new RuntimeException(
                    "Error saving booking."
            );
        }
    }

    private void saveAllBookings() {

        try (FileWriter writer =
                     new FileWriter(bookingFile)) {

            for (Booking booking : bookings) {

                writer.write(booking.toString());
                writer.write(System.lineSeparator());
            }

        } catch (IOException e) {

            throw new RuntimeException(
                    "Error updating booking file."
            );
        }
    }

    private void loadBookings() {

        File file = new File(bookingFile);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader =
                     new BufferedReader(
                             new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|");

                if (data.length != 11) {
                    continue;
                }

                try {

                    Booking booking = new Booking(
                            data[0].trim(),
                            data[1].trim(),
                            data[2].trim(),
                            Integer.parseInt(data[3].trim()),
                            data[4].trim(),
                            data[5].trim(),
                            data[6].trim(),
                            Integer.parseInt(data[7].trim()),
                            Double.parseDouble(data[8].trim()),
                            data[9].trim(),
                            data[10].trim()
                    );

                    bookings.add(booking);

                    Room room =
                            findRoom(
                                    booking.getRoomNumber()
                            );

                    if (room != null) {
                        room.setAvailable(false);
                    }

                } catch (NumberFormatException e) {

                    System.out.println(
                            "Invalid booking record."
                    );
                }
            }

        } catch (IOException e) {

            System.out.println(
                    "Could not load booking data."
            );
        }
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public List<Booking> getBookings() {
        return bookings;
    }
}