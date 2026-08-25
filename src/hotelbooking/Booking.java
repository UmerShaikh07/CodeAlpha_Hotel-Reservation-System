package hotelbooking;

public class Booking {

    private String bookingId;
    private String guestName;
    private String phone;
    private int roomNumber;
    private String roomType;
    private String checkIn;
    private String checkOut;
    private int nights;
    private double amount;
    private String paymentMethod;
    private String paymentStatus;

    public Booking(
            String bookingId,
            String guestName,
            String phone,
            int roomNumber,
            String roomType,
            String checkIn,
            String checkOut,
            int nights,
            double amount,
            String paymentMethod,
            String paymentStatus) {

        this.bookingId = bookingId;
        this.guestName = guestName;
        this.phone = phone;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.nights = nights;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getPhone() {
        return phone;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public String getCheckIn() {
        return checkIn;
    }

    public String getCheckOut() {
        return checkOut;
    }

    public int getNights() {
        return nights;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    @Override
    public String toString() {

        return bookingId + " | "
                + guestName + " | "
                + phone + " | "
                + roomNumber + " | "
                + roomType + " | "
                + checkIn + " | "
                + checkOut + " | "
                + nights + " | "
                + amount + " | "
                + paymentMethod + " | "
                + paymentStatus;
    }
}