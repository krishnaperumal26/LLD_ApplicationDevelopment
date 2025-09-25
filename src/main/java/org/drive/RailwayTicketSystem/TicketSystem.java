package org.drive.RailwayTicketSystem;
import java.util.*;

public class TicketSystem {
    private final List<String> availableBerths  =new ArrayList<>(Arrays.asList("L","U","M"));
    private final Queue<Passenger> racQueue  = new LinkedList<>();
    private final Queue<Passenger> waitingListQueue  = new LinkedList<>();
    private final List<Passenger> confirmedPassenger = new ArrayList<>();
    private int ticketCounter = 1;

    //setup
    int berthCounter = 1;
    int racCounter = 1;
    int waitingListCounter = 1;

    static int passengerId=1;
    //book ticket
    public void bookTicket(String name, int age, String gender, String berthPreference)
    {
        String ticketId = "T"+ticketCounter++;
        Passenger passenger;
        if(!availableBerths.isEmpty())
        {
            String allocatedBerth = allocateBerth(age, gender, berthPreference);
            passenger = new Passenger(passengerId++,ticketId, allocatedBerth, berthPreference, gender, age, name);
            confirmedPassenger.add(passenger);
            availableBerths.remove(allocatedBerth);
            System.out.println("Ticket Confirmed : "+passenger);
        }
        else if(racQueue.size()<racCounter){
            passenger = new Passenger(passengerId++,ticketId, "RAC", berthPreference, gender, age, name);
            racQueue.offer(passenger);
            System.out.println("Ticket in RAC : "+passenger);
        }
        else if(waitingListQueue.size()<waitingListCounter){
            passenger = new Passenger(passengerId++,ticketId, "Waiting List", berthPreference, gender, age, name);
            waitingListQueue.offer(passenger);
            System.out.println("Ticket in Waiting List : "+passenger);
        }
        else {
            //If not berth or RAC or waiting list available
            System.out.println("No tickets available");
        }
    }

    public void cancelTicket(String ticketId)
    {
        Optional<Passenger> passengerOptional = confirmedPassenger.stream().filter(p->p.ticketId.equals(ticketId)).findFirst();
        //or
//        for(Passenger conPas : confirmedPassenger)
//        {
//            if(conPas.ticketId.equals(ticketId))
//            {
//                Passenger passenger = conPas;
//            }
//        }
        if(passengerOptional.isPresent()){
            Passenger passenger = passengerOptional.get();
            confirmedPassenger.remove(passenger);
            availableBerths.add(passenger.allocatedBirth);
            if(!racQueue.isEmpty())
            {
                Passenger racPassenger = racQueue.poll();
                String allocatedBerth = allocateBerth(racPassenger.age, racPassenger.gender, racPassenger.berthPreference);
                racPassenger.allocatedBirth = allocatedBerth;
                confirmedPassenger.add(racPassenger);
                availableBerths.remove(allocatedBerth);
                System.out.println("RAC ticket moved to Confirmed : "+racPassenger);
            }
            if(!waitingListQueue.isEmpty())
            {
                Passenger waitingPassenger = waitingListQueue.poll();
                waitingPassenger.allocatedBirth = "RAC";
                racQueue.offer(waitingPassenger);
                System.out.println("Waiting List ticket moved to RAC : "+waitingPassenger);
            }
            System.out.println("Ticket Cancelled for id : "+ticketId);
        }
        else{
            System.out.println("No tickets available with id : "+ticketId);
        }
    }
    private String allocateBerth(int age, String gender, String berthPreference) {
        if( (age>60 || gender.toUpperCase().startsWith("F")) && availableBerths.contains("L"))
        {
            return "L";
        }
        if(availableBerths.contains(berthPreference))
            return berthPreference;
        return availableBerths.getFirst();
    }

    public void printBookedTickets()
    {
        if(confirmedPassenger.isEmpty())
        {
            System.out.println("No confirmed tickets available");
        }
        else {
            System.out.println("Confirmed tickets");
            for(Passenger passenger : confirmedPassenger)
            {
                System.out.println(passenger);
            }
        }
    }

    public void printRACTickets()
    {
        if(racQueue.isEmpty())
        {
            System.out.println("No RAC tickets available");
        }
        else {
            System.out.println("RAC tickets");
            for(Passenger passenger : racQueue)
            {
                System.out.println(passenger);
            }
        }
    }

    public void printWaitingListTickets()
    {
        if(waitingListQueue.isEmpty())
        {
            System.out.println("No Waiting List tickets available");
        }
        else {
            System.out.println("Waiting List tickets");
            for(Passenger passenger : waitingListQueue)
            {
                System.out.println(passenger);
            }
        }
    }

    public void printAvailableTickets()
    {
        System.out.println("Available Berths :"+availableBerths.size());
        System.out.println("Available RAC : "+ (racCounter - racQueue.size()));
        System.out.println("Available Waiting Lists :"+ (waitingListCounter - waitingListQueue.size()));
    }


}
