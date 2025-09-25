package org.drive.TaxiBookingApplication;

import java.util.ArrayList;
import java.util.List;

public class Taxi {
    private int taxiId;
    private char currentPoint;
    private int totalEarnings;
    private List<Booking> bookings = new ArrayList<Booking>();

    public Taxi(int taxiId) {
        this.taxiId = taxiId;
        this.currentPoint = 'A';
        this.totalEarnings = 0;
    }

    public int getTaxiId() {
        return taxiId;
    }

    public void setTaxiId(int taxiId) {
        this.taxiId = taxiId;
    }

    public char getCurrentPoint() {
        return currentPoint;
    }

    public void setCurrentPoint(char currentPoint) {
        this.currentPoint = currentPoint;
    }

    public int getTotalEarnings() {
        return totalEarnings;
    }

    public void setTotalEarnings(int totalEarnings) {
        this.totalEarnings = totalEarnings;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    public boolean isAvailable(int requestedTime)
    {
        if(bookings.isEmpty())
        {
            return true;
        }
        Booking lastBooking = bookings.get(bookings.size()-1);
        if(lastBooking.getDropoffTime()<=requestedTime)
        {
            return true;
        }
        else {
            return false;
        }
    }

    public int calculateEarnings(char from, char to)
    {
        int distance = Math.abs(from - to)*15;
        return 100 + ((distance - 5)*10);
    }

    public void addBooking(Booking booking)
    {
        bookings.add(booking);
        currentPoint = booking.getTo();
        totalEarnings+=booking.getAmount();
    }

}
