package org.drive.TaxiBookingApplication;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//https://justwritecode.in/taxi-booking-application-zoho-round-3/
/*Design a call taxi booking application with the following constraints:
        There are 6 points (A, B, C, D, E, F) arranged linearly, and the distance between consecutive points is 15 km.
        The travel time between two consecutive points is 1 hour.
        All taxis start from point A.
        Minimum fare: Rs. 100 for the first 5 km. For every additional kilometer, Rs. 10 is charged.
        Allocate a free taxi that is closest to the customer. If two taxis are at the same distance, the one with lower earnings should be allotted.
        If no taxis are available, reject the booking.
        Display the earnings and booking details of each taxi after every booking.*/

public class TaxiBookingSystem {
    static Scanner sc = new Scanner(System.in);
    static List<Taxi> taxies = new ArrayList<Taxi>();
    static int customerCount = 1;
    public static void main(String[] args) {
        boolean flag = true;
        System.out.println("Welcome to Taxi Booking System");
        System.out.println("Enter the number of taxi");
        int n = sc.nextInt();
        //initialize taxi
        for(int i = 1; i <= n; i++){
            taxies.add(new Taxi(i));
        }
        while (flag) {
            System.out.println("1. BookTaxi");
            System.out.println("2. Display Taxi Details");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch(choice) {
                case 1: bookTaxi(); break;
                case 2: displayTaxiDetails(); break;
                case 3: flag = false ; break;
                default: System.out.println("Invalid choice. Input should be between 1 to 3"); break;
            }
        }
    }

    public static void bookTaxi()
    {
        System.out.println("Enter the pickup point (A-F):");
        char pickup = sc.next().charAt(0);
        System.out.println("Enter the drop point (A-F):");
        char drop = sc.next().charAt(0);
        System.out.println("Enter the pickup time :");
        int pickupTime = sc.nextInt();
        Taxi selectedTaxi = null;
        int minDistance= Integer.MAX_VALUE;
        for(Taxi taxi : taxies){
            if(taxi.isAvailable(pickupTime)){
                int distance = taxi.getCurrentPoint() - pickup;
                if(distance < minDistance || (distance == minDistance && taxi.getTotalEarnings() < selectedTaxi.getTotalEarnings()))
                {
                    selectedTaxi = taxi;
                    minDistance = distance;
                }
            }
        }
        if(selectedTaxi == null)
        {
            System.out.println("No taxi available");
            return;
        }

        int dropTime = Math.abs(drop-pickup) + pickupTime;
        int amount = selectedTaxi.calculateEarnings(pickup, drop);
        int bookingId = selectedTaxi.getBookings().size() + 1;

        Booking currentBooking = new Booking(bookingId, customerCount++, pickup, drop, pickupTime, dropTime, amount);
        selectedTaxi.addBooking(currentBooking);
        System.out.println("Taxi-" + selectedTaxi.getTaxiId() + " is allocated.");




    }
    public static void displayTaxiDetails() {
        for (Taxi taxi : taxies) {
            System.out.println("Taxi-" + taxi.getTaxiId() + " Total Earnings: Rs." + taxi.getTotalEarnings());
            System.out.printf("%-10s %-10s %-5s %-5s %-12s %-9s %-6s%n",
                    "BookingID", "CustomerID", "From", "To", "PickupTime", "DropTime", "Amount");
            for (Booking booking : taxi.getBookings()) {
                System.out.printf("%-10d %-10d %-5c %-5c %-12d %-9d %-6d%n",
                        booking.getBookingId(), booking.getCustomerId(), booking.getFrom(), booking.getTo(),
                        booking.getPickUpTime(), booking.getDropoffTime(), booking.getAmount());
            }
        }
    }
}
