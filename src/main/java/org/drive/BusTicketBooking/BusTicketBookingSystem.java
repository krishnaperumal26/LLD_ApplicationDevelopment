package org.drive.BusTicketBooking

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BusTicketBookingSystem {
    private List<Customer> customers;
    private List<Bus> buses;
    private List<Ticket> tickets;
    private int customerIdCounter;
    private int busIdCounter;
    private int ticketIdCounter;
    private Customer currentCustomer;

    public BusTicketBookingSystem() {
        customers = new ArrayList<>();
        buses = new ArrayList<>();
        tickets = new ArrayList<>();
        customerIdCounter = 1;
        busIdCounter = 1;
        ticketIdCounter = 1;
        currentCustomer = null;
        initializeBuses();
    }

    private void initializeBuses() {
        // Adding some sample buses
        buses.add(new Bus(busIdCounter++, "AC", "Seater", 30));
        buses.add(new Bus(busIdCounter++, "Non-AC", "Seater", 40));
        buses.add(new Bus(busIdCounter++, "AC", "Sleeper", 20));
        buses.add(new Bus(busIdCounter++, "Non-AC", "Sleeper", 25));
    }

    public void signUp(Scanner scanner) {
        System.out.println("Enter your name:");
        String name = scanner.nextLine();
        System.out.println("Enter your password:");
        String password = scanner.nextLine();
        System.out.println("Enter your age:");
        int age = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        System.out.println("Enter your gender:");
        String gender = scanner.nextLine();

        Customer customer = new Customer(customerIdCounter++, name, password, age, gender);
        customers.add(customer);
        System.out.println("Sign up successful! Your customer ID is: " + customer.getId());
    }

    public boolean login(Scanner scanner) {
        System.out.println("Enter your customer ID:");
        int id = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        System.out.println("Enter your password:");
        String password = scanner.nextLine();

        for (Customer customer : customers) {
            if (customer.getId() == id && customer.getPassword().equals(password)) {
                currentCustomer = customer;
                System.out.println("Login successful! Welcome, " + customer.getName());
                return true;
            }
        }
        System.out.println("Invalid credentials!");
        return false;
    }

    public void showAvailableBuses() {
        System.out.println("\nAvailable Buses:");
        for (Bus bus : buses) {
            System.out.println(bus);
        }
    }

    public void bookTicket(Scanner scanner) {
        if (currentCustomer == null) {
            System.out.println("Please login first!");
            return;
        }

        showAvailableBuses();
        System.out.println("\nEnter bus ID:");
        int busId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Bus selectedBus = null;
        for (Bus bus : buses) {
            if (bus.getId() == busId) {
                selectedBus = bus;
                break;
            }
        }

        if (selectedBus == null) {
            System.out.println("Invalid bus ID!");
            return;
        }

        selectedBus.showAvailableSeats();
        System.out.println("Enter number of tickets to book:");
        int numberOfTickets = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (numberOfTickets > selectedBus.getAvailableSeats()) {
            System.out.println("Not enough seats available!");
            return;
        }

        List<Integer> seatsToBook = new ArrayList<>();
        for (int i = 0; i < numberOfTickets; i++) {
            System.out.println("Enter seat number for ticket " + (i + 1) + ":");
            int seatNumber = scanner.nextInt() - 1; // Convert to 0-based index
            scanner.nextLine(); // Consume newline

            if (seatNumber < 0 || seatNumber >= selectedBus.getTotalSeats()) {
                System.out.println("Invalid seat number!");
                return;
            }

            if (!selectedBus.bookSeat(seatNumber)) {
                System.out.println("Seat " + (seatNumber + 1) + " is already booked!");
                return;
            }
            seatsToBook.add(seatNumber);
        }

        // Calculate fare (simple calculation for demonstration)
        double baseFare = selectedBus.getBusType().equals("AC") ? 1000 : 500;
        baseFare += selectedBus.getSeatType().equals("Sleeper") ? 500 : 0;
        double totalFare = baseFare * numberOfTickets;

        Ticket ticket = new Ticket(ticketIdCounter++, selectedBus, numberOfTickets, totalFare, currentCustomer.getId());
        for (int seat : seatsToBook) {
            ticket.addBookedSeat(seat);
        }
        tickets.add(ticket);

        System.out.println("\nBooking successful!");
        System.out.println("Ticket ID: " + ticket.getId());
        System.out.println("Total Fare: " + totalFare);
        System.out.println("Booked Seats: " + seatsToBook);
    }

    public void viewTickets() {
        if (currentCustomer == null) {
            System.out.println("Please login first!");
            return;
        }

        System.out.println("\nYour Tickets:");
        boolean found = false;
        for (Ticket ticket : tickets) {
            if (ticket.getCustomerId() == currentCustomer.getId()) {
                System.out.println(ticket);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No tickets found!");
        }
    }

    public void cancelTicket(Scanner scanner) {
        if (currentCustomer == null) {
            System.out.println("Please login first!");
            return;
        }

        viewTickets();
        System.out.println("\nEnter ticket ID to cancel:");
        int ticketId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Ticket ticketToCancel = null;
        for (Ticket ticket : tickets) {
            if (ticket.getId() == ticketId && ticket.getCustomerId() == currentCustomer.getId()) {
                ticketToCancel = ticket;
                break;
            }
        }

        if (ticketToCancel == null) {
            System.out.println("Invalid ticket ID!");
            return;
        }

        // Cancel seats
        Bus bus = ticketToCancel.getBus();
        for (int seat : ticketToCancel.getBookedSeats()) {
            bus.cancelSeat(seat);
        }

        tickets.remove(ticketToCancel);
        System.out.println("Ticket cancelled successfully!");
        System.out.println("Refund amount: " + ticketToCancel.getFare());
    }

    public void showBusSummary() {
        System.out.println("\nBus Summary:");
        for (Bus bus : buses) {
            System.out.println("Bus ID: " + bus.getId());
            System.out.println("Type: " + bus.getBusType());
            System.out.println("Seat Type: " + bus.getSeatType());
            System.out.println("Total Seats: " + bus.getTotalSeats());
            System.out.println("Booked Seats: " + (bus.getTotalSeats() - bus.getAvailableSeats()));
            System.out.println("Available Seats: " + bus.getAvailableSeats());
            System.out.println();
        }
    }

    public static void main(String[] args) {
        BusTicketBookingSystem system = new BusTicketBookingSystem();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nBus Ticket Booking System");
            System.out.println("1. Sign Up");
            System.out.println("2. Login");
            System.out.println("3. Show Available Buses");
            System.out.println("4. Book Ticket");
            System.out.println("5. View Tickets");
            System.out.println("6. Cancel Ticket");
            System.out.println("7. Show Bus Summary");
            System.out.println("8. Exit");
            System.out.println("Enter your choice:");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    system.signUp(scanner);
                    break;
                case 2:
                    system.login(scanner);
                    break;
                case 3:
                    system.showAvailableBuses();
                    break;
                case 4:
                    system.bookTicket(scanner);
                    break;
                case 5:
                    system.viewTickets();
                    break;
                case 6:
                    system.cancelTicket(scanner);
                    break;
                case 7:
                    system.showBusSummary();
                    break;
                case 8:
                    System.out.println("Thank you for using Bus Ticket Booking System!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
} 