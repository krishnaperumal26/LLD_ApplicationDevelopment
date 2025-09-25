package org.drive.TaxiBookingApplication;

public class Booking {
    private int bookingId;
    private int customerId;
    private char from;
    private char to;
    private int pickUpTime;
    private int dropoffTime;
    private int amount;

    public Booking(int bookingId, int customerId, char from, char to, int pickUpTime, int dropoffTime, int amount) {
        this.bookingId = bookingId;
        this.customerId = customerId;
        this.from = from;
        this.to = to;
        this.pickUpTime = pickUpTime;
        this.dropoffTime = dropoffTime;
        this.amount = amount;
    }


    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public char getFrom() {
        return from;
    }

    public void setFrom(char from) {
        this.from = from;
    }

    public char getTo() {
        return to;
    }

    public void setTo(char to) {
        this.to = to;
    }

    public int getPickUpTime() {
        return pickUpTime;
    }

    public void setPickUpTime(int pickUpTime) {
        this.pickUpTime = pickUpTime;
    }

    public int getDropoffTime() {
        return dropoffTime;
    }

    public void setDropoffTime(int dropoffTime) {
        this.dropoffTime = dropoffTime;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }
}
