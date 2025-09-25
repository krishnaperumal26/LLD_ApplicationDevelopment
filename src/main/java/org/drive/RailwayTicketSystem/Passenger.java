package org.drive.RailwayTicketSystem;

public class Passenger {
    int passengerId;
    String name;
    int age;
    String gender;
    String berthPreference;
    String allocatedBirth;
    String ticketId;

    public Passenger(int passengerId, String ticketId, String allocatedBirth, String berthPreference, String gender, int age, String name) {
        this.passengerId = passengerId;
        this.ticketId = ticketId;
        this.allocatedBirth = allocatedBirth;
        this.berthPreference = berthPreference;
        this.gender = gender;
        this.age = age;
        this.name = name;
    }

    @Override
    public String toString()
    {
        return "Ticket ID:"+ticketId+", Passenger Id :"+passengerId+", Name: "+name+", Age: "+age+", Gender: "+gender+",Berth: "+allocatedBirth;
    }
}
