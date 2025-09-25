package org.drive.FlightTicketBookingSystem;

public class Passenger {
    private String passengerId;
    private String passengerName;
    private String passengerAge;
    private int seatsBooked;
    private String bookingId;

    public Passenger(String passengerId, String passengerName, String passengerAge, int seatsBooked, String bookingId) {
        this.passengerId = passengerId;
        this.passengerName = passengerName;
        this.passengerAge = passengerAge;
        this.seatsBooked = seatsBooked;
        this.bookingId = bookingId;
    }

    public String getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(String passengerId) {
        this.passengerId = passengerId;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public String getPassengerAge() {
        return passengerAge;
    }

    public void setPassengerAge(String passengerAge) {
        this.passengerAge = passengerAge;
    }

    public int getSeatsBooked() {
        return seatsBooked;
    }

    public void setSeatsBooked(int seatsBooked) {
        this.seatsBooked = seatsBooked;
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    @Override
    public String toString() {
        return "Passenger { bookingId ='"+bookingId+"', name ='"+passengerName+"', age ='"+passengerAge+"', seatsBooked ='"+seatsBooked+"'}";
    }
}
