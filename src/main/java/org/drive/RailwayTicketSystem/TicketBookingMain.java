package org.drive.RailwayTicketSystem;

import java.util.Scanner;

/*
Conditions for Booking:

If the passenger is a senior citizen (>60 years) or a female, a lower berth should be allocated if available.
If all berths are full, assign RAC.
If RAC is full, assign Waiting List.
If Waiting List exceeds 10 passengers, display “No tickets available”.
Conditions for Cancellation:

On canceling a confirmed ticket, an RAC ticket should move to confirmed, and a waiting-list ticket should move to RAC.
Conditions for Printing Tickets:

Booked Tickets: Display all confirmed passengers with details.
Available Tickets: Show available berths, RAC slots, and Waiting List slots.
 */
public class TicketBookingMain {
    public static void main(String[] args) {
        TicketSystem ts = new TicketSystem();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("Railway Ticket booking System");
            System.out.println("1. Book Ticket");
            System.out.println("2. Cancel Ticket");
            System.out.println("3. View Confirmed Ticket");
            System.out.println("4. View Available Ticket");
            System.out.println("5. View RAC Ticket");
            System.out.println("6. View Waiting List Ticket");
            System.out.println("7. Exit");
            System.out.println("Enter your choice : ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.println("Enter Name :");
                    String name = sc.nextLine();
                    System.out.println("Enter age");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter gender (male/female):");
                    String gender = sc.nextLine();
                    System.out.println("Enter Berth Preference (L/M/U):");
                    String berthPreference = sc.nextLine();
                    ts.bookTicket(name, age, gender, berthPreference);
                    break;
                case 2:
                    System.out.println("Enter ticket number to cancel :");
                    String ticketId = sc.nextLine();
                    ts.cancelTicket(ticketId);
                    break;
                case 3:
                    ts.printBookedTickets();
                    break;
                case 4:
                    ts.printAvailableTickets();
                    break;
                case 5:
                    ts.printRACTickets();
                    break;
                case 6:
                    ts.printWaitingListTickets();
                    break;
                case 7:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
