package org.drive.TrainTicketBooking;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Complete Railway Ticket Booking System
 *
 * Features:
 * - Book tickets between stations A, B, C, D, E
 * - Cancel tickets (full/partial)
 * - Waiting list management (max 2 seats)
 * - Real-time seat availability
 * - Visual seat chart display
 *
 * Author: Railway Booking System
 * Date: September 27, 2025
 */
public class RailwayBookingSystem {

    // ==================== ENUMS AND INNER CLASSES ====================

    /**
     * Ticket status enumeration
     */
    public enum Status {
        BOOKED, CANCELED, WAITING_LIST
    }

    /**
     * Ticket class representing a single booking
     */
    public static class Ticket {
        private static int pnrCounter = 1000; // Start PNR from 1000

        private final int pnr;
        private final char source;
        private final char destination;
        private int seats;
        private Status status;
        private final String bookingTime;

        public Ticket(char source, char destination, int seats, Status status) {
            this.pnr = ++pnrCounter;
            this.source = source;
            this.destination = destination;
            this.seats = seats;
            this.status = status;
            this.bookingTime = new Date().toString();
        }

        // Getters and Setters
        public int getPnr() { return pnr; }
        public char getSource() { return source; }
        public char getDestination() { return destination; }
        public int getSeats() { return seats; }
        public Status getStatus() { return status; }
        public String getBookingTime() { return bookingTime; }

        public void setSeats(int seats) { this.seats = seats; }
        public void setStatus(Status status) { this.status = status; }

        @Override
        public String toString() {
            return String.format("PNR: %d | %c→%c | Seats: %d | Status: %s",
                    pnr, source, destination, seats, status);
        }
    }

    // ==================== SYSTEM COMPONENTS ====================

    private static RailwayBookingSystem instance;

    // Data Storage
    private final Map<Integer, Ticket> bookedTickets;
    private final Map<Integer, Ticket> canceledTickets;
    private final ConcurrentHashMap<Integer, Ticket> waitingList;
    private final Map<Integer, Integer> partialCancellations;

    // Seat Management (A-B, B-C, C-D, D-E segments)
    private final int[] seatsAvailable;
    private static final int TOTAL_SEATS_PER_SEGMENT = 8;
    private static final int MAX_WAITING_LIST_SEATS = 2;
    private int waitingListSeatsBooked;

    // Station Configuration
    private static final char[] STATIONS = {'A', 'B', 'C', 'D', 'E'};
    private static final int TOTAL_SEGMENTS = STATIONS.length - 1;

    // ==================== CONSTRUCTOR AND SINGLETON ====================

    private RailwayBookingSystem() {
        bookedTickets = new HashMap<>();
        canceledTickets = new HashMap<>();
        waitingList = new ConcurrentHashMap<>();
        partialCancellations = new HashMap<>();
        seatsAvailable = new int[TOTAL_SEGMENTS];
        Arrays.fill(seatsAvailable, TOTAL_SEATS_PER_SEGMENT);
        waitingListSeatsBooked = 0;
    }

    public static RailwayBookingSystem getInstance() {
        if (instance == null) {
            instance = new RailwayBookingSystem();
        }
        return instance;
    }

    // ==================== TICKET BOOKING LOGIC ====================

    /**
     * Books a ticket from source to destination
     * @param source Starting station
     * @param destination Ending station
     * @param seats Number of seats to book
     * @return Booking result message
     */
    public String bookTicket(char source, char destination, int seats) {
        // Input validation
        if (!isValidStation(source) || !isValidStation(destination)) {
            return "❌ Invalid station! Use stations A, B, C, D, or E.";
        }

        if (source == destination) {
            return "❌ Source and destination cannot be the same!";
        }

        if (seats <= 0) {
            return "❌ Number of seats must be positive!";
        }

        if (source > destination) {
            return "❌ Invalid route! Train only goes from A to E.";
        }

        // Check seat availability
        if (areSeatsAvailable(source, destination, seats)) {
            // Book the ticket
            Ticket ticket = new Ticket(source, destination, seats, Status.BOOKED);
            bookedTickets.put(ticket.getPnr(), ticket);

            // Update seat availability
            updateSeatsAvailability(source, destination, -seats);

            return String.format("✅ BOOKING CONFIRMED!\n   PNR: %d\n   Route: %c → %c\n   Seats: %d",
                    ticket.getPnr(), source, destination, seats);
        } else {
            // Try to add to waiting list
            return addToWaitingList(source, destination, seats);
        }
    }

    /**
     * Adds ticket to waiting list if possible
     */
    private String addToWaitingList(char source, char destination, int seats) {
        if (waitingListSeatsBooked + seats > MAX_WAITING_LIST_SEATS) {
            return String.format("❌ BOOKING FAILED!\n   No seats available for %c → %c\n   Waiting list full!",
                    source, destination);
        }

        Ticket waitingTicket = new Ticket(source, destination, seats, Status.WAITING_LIST);
        waitingList.put(waitingTicket.getPnr(), waitingTicket);
        waitingListSeatsBooked += seats;

        return String.format("⏳ ADDED TO WAITING LIST!\n   PNR: %d\n   Route: %c → %c\n   Seats: %d",
                waitingTicket.getPnr(), source, destination, seats);
    }

    // ==================== TICKET CANCELLATION LOGIC ====================

    /**
     * Cancels a ticket (full or partial)
     * @param pnr PNR number
     * @param seatsToCancel Number of seats to cancel
     * @return Cancellation result message
     */
    public String cancelTicket(int pnr, int seatsToCancel) {
        Ticket ticket = findTicket(pnr);

        if (ticket == null) {
            return "❌ Ticket not found with PNR: " + pnr;
        }

        if (seatsToCancel <= 0 || seatsToCancel > ticket.getSeats()) {
            return "❌ Invalid number of seats to cancel!";
        }

        // Handle waiting list cancellation
        if (ticket.getStatus() == Status.WAITING_LIST) {
            return cancelWaitingListTicket(pnr, seatsToCancel, ticket);
        }

        // Handle booked ticket cancellation
        return cancelBookedTicket(pnr, seatsToCancel, ticket);
    }

    /**
     * Cancels waiting list ticket
     */
    private String cancelWaitingListTicket(int pnr, int seatsToCancel, Ticket ticket) {
        if (seatsToCancel == ticket.getSeats()) {
            // Full cancellation
            waitingList.remove(pnr);
            waitingListSeatsBooked -= seatsToCancel;
            return String.format("✅ WAITING LIST TICKET CANCELED!\n   PNR: %d fully canceled", pnr);
        } else {
            // Partial cancellation
            ticket.setSeats(ticket.getSeats() - seatsToCancel);
            waitingListSeatsBooked -= seatsToCancel;
            return String.format("✅ PARTIAL CANCELLATION!\n   PNR: %d - %d seats canceled\n   Remaining: %d seats",
                    pnr, seatsToCancel, ticket.getSeats());
        }
    }

    /**
     * Cancels booked ticket
     */
    private String cancelBookedTicket(int pnr, int seatsToCancel, Ticket ticket) {
        String result;

        if (seatsToCancel == ticket.getSeats()) {
            // Full cancellation
            ticket.setStatus(Status.CANCELED);
            canceledTickets.put(pnr, ticket);
            bookedTickets.remove(pnr);

            // Add any previously partial cancellations
            Integer previousCancellations = partialCancellations.get(pnr);
            if (previousCancellations != null) {
                ticket.setSeats(ticket.getSeats() + previousCancellations);
                partialCancellations.remove(pnr);
            }

            result = String.format("✅ TICKET CANCELED!\n   PNR: %d fully canceled", pnr);
        } else {
            // Partial cancellation
            ticket.setSeats(ticket.getSeats() - seatsToCancel);
            partialCancellations.merge(pnr, seatsToCancel, Integer::sum);

            result = String.format("✅ PARTIAL CANCELLATION!\n   PNR: %d - %d seats canceled\n   Remaining: %d seats",
                    pnr, seatsToCancel, ticket.getSeats());
        }

        // Update seat availability
        updateSeatsAvailability(ticket.getSource(), ticket.getDestination(), seatsToCancel);

        // Process waiting list for potential confirmations
        String waitingListResult = processWaitingList();
        if (!waitingListResult.isEmpty()) {
            result += "\n\n" + waitingListResult;
        }

        return result;
    }

    // ==================== WAITING LIST PROCESSING ====================

    /**
     * Processes waiting list after cancellations
     * @return Result of waiting list processing
     */
    private String processWaitingList() {
        StringBuilder result = new StringBuilder();
        List<Integer> confirmedPNRs = new ArrayList<>();

        for (Ticket waitingTicket : waitingList.values()) {
            if (areSeatsAvailable(waitingTicket.getSource(), waitingTicket.getDestination(), waitingTicket.getSeats())) {
                // Confirm the waiting list ticket
                waitingTicket.setStatus(Status.BOOKED);
                bookedTickets.put(waitingTicket.getPnr(), waitingTicket);
                updateSeatsAvailability(waitingTicket.getSource(), waitingTicket.getDestination(), -waitingTicket.getSeats());
                waitingListSeatsBooked -= waitingTicket.getSeats();
                confirmedPNRs.add(waitingTicket.getPnr());

                result.append(String.format("🎉 WAITING LIST CONFIRMED!\n   PNR: %d promoted to BOOKED\n",
                        waitingTicket.getPnr()));
            }
        }

        // Remove confirmed tickets from waiting list
        for (int pnr : confirmedPNRs) {
            waitingList.remove(pnr);
        }

        return result.toString();
    }

    // ==================== UTILITY METHODS ====================

    /**
     * Checks if seats are available for the given route
     */
    private boolean areSeatsAvailable(char source, char destination, int seats) {
        int startSegment = source - 'A';
        int endSegment = destination - 'A';

        for (int i = startSegment; i < endSegment; i++) {
            if (seatsAvailable[i] < seats) {
                return false;
            }
        }
        return true;
    }

    /**
     * Updates seat availability after booking/cancellation
     */
    private void updateSeatsAvailability(char source, char destination, int seatChange) {
        int startSegment = source - 'A';
        int endSegment = destination - 'A';

        for (int i = startSegment; i < endSegment; i++) {
            seatsAvailable[i] -= seatChange; // negative for booking, positive for cancellation
        }
    }

    /**
     * Finds a ticket by PNR in all lists
     */
    private Ticket findTicket(int pnr) {
        Ticket ticket = bookedTickets.get(pnr);
        if (ticket != null) return ticket;

        return waitingList.get(pnr);
    }

    /**
     * Validates if station is valid
     */
    private boolean isValidStation(char station) {
        return station >= 'A' && station <= 'E';
    }

    // ==================== DISPLAY METHODS ====================

    /**
     * Displays complete system status
     */
    public void displaySystemStatus() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("🚆 RAILWAY BOOKING SYSTEM STATUS");
        System.out.println("=".repeat(60));

        displayBookedTickets();
        displayCanceledTickets();
        displayWaitingList();
        displaySeatAvailability();
        displaySeatChart();
    }

    private void displayBookedTickets() {
        System.out.println("\n📋 BOOKED TICKETS:");
        if (bookedTickets.isEmpty()) {
            System.out.println("   No booked tickets");
        } else {
            bookedTickets.values().forEach(ticket -> System.out.println("   " + ticket));
        }
    }

    private void displayCanceledTickets() {
        System.out.println("\n❌ CANCELED TICKETS:");
        if (canceledTickets.isEmpty()) {
            System.out.println("   No canceled tickets");
        } else {
            canceledTickets.values().forEach(ticket -> System.out.println("   " + ticket));
        }
    }

    private void displayWaitingList() {
        System.out.println("\n⏳ WAITING LIST:");
        if (waitingList.isEmpty()) {
            System.out.println("   No tickets in waiting list");
        } else {
            waitingList.values().forEach(ticket -> System.out.println("   " + ticket));
        }
        System.out.println("   Waiting list capacity: " + waitingListSeatsBooked + "/" + MAX_WAITING_LIST_SEATS);
    }

    private void displaySeatAvailability() {
        System.out.println("\n💺 SEAT AVAILABILITY:");
        for (int i = 0; i < TOTAL_SEGMENTS; i++) {
            char from = (char)('A' + i);
            char to = (char)('A' + i + 1);
            System.out.printf("   %c → %c: %d/%d seats available%n",
                    from, to, seatsAvailable[i], TOTAL_SEATS_PER_SEGMENT);
        }
    }

    private void displaySeatChart() {
        System.out.println("\n🗺️  VISUAL SEAT CHART:");
        System.out.println("   Segment  | 1  2  3  4  5  6  7  8");
        System.out.println("   ---------|" + "-".repeat(24));

        for (int i = 0; i < TOTAL_SEGMENTS; i++) {
            char from = (char)('A' + i);
            char to = (char)('A' + i + 1);
            int bookedSeats = TOTAL_SEATS_PER_SEGMENT - seatsAvailable[i];

            System.out.printf("   %c → %c    |", from, to);

            // Show booked seats with *
            for (int j = 0; j < TOTAL_SEATS_PER_SEGMENT; j++) {
                if (j < bookedSeats) {
                    System.out.print(" * ");
                } else {
                    System.out.print(" - ");
                }
            }
            System.out.println();
        }
        System.out.println("   Legend: * = Booked, - = Available");
    }

    // ==================== MAIN METHOD AND USER INTERFACE ====================

    public static void main(String[] args) {
        RailwayBookingSystem system = RailwayBookingSystem.getInstance();
        Scanner scanner = new Scanner(System.in);

        System.out.println("🚆 Welcome to Railway Booking System!");
        System.out.println("Stations: A → B → C → D → E");
        System.out.println("Each segment has 8 seats available");

        while (true) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("MAIN MENU:");
            System.out.println("1. 📝 Book Ticket");
            System.out.println("2. ❌ Cancel Ticket");
            System.out.println("3. 📊 Display System Status");
            System.out.println("4. 🚪 Exit");
            System.out.print("Choose an option (1-4): ");

            try {
                int choice = scanner.nextInt();

                switch (choice) {
                    case 1 -> handleBooking(scanner, system);
                    case 2 -> handleCancellation(scanner, system);
                    case 3 -> system.displaySystemStatus();
                    case 4 -> {
                        System.out.println("👋 Thank you for using Railway Booking System!");
                        return;
                    }
                    default -> System.out.println("❌ Invalid option! Please choose 1-4.");
                }
            } catch (Exception e) {
                System.out.println("❌ Invalid input! Please enter a number.");
                scanner.nextLine(); // Clear invalid input
            }
        }
    }

    private static void handleBooking(Scanner scanner, RailwayBookingSystem system) {
        try {
            System.out.print("Enter source station (A-E): ");
            char source = scanner.next().toUpperCase().charAt(0);

            System.out.print("Enter destination station (A-E): ");
            char destination = scanner.next().toUpperCase().charAt(0);

            System.out.print("Enter number of seats: ");
            int seats = scanner.nextInt();

            String result = system.bookTicket(source, destination, seats);
            System.out.println("\n" + result);

        } catch (Exception e) {
            System.out.println("❌ Invalid input! Please try again.");
            scanner.nextLine(); // Clear invalid input
        }
    }

    private static void handleCancellation(Scanner scanner, RailwayBookingSystem system) {
        try {
            System.out.print("Enter PNR number: ");
            int pnr = scanner.nextInt();

            System.out.print("Enter number of seats to cancel: ");
            int seats = scanner.nextInt();

            String result = system.cancelTicket(pnr, seats);
            System.out.println("\n" + result);

        } catch (Exception e) {
            System.out.println("❌ Invalid input! Please try again.");
            scanner.nextLine(); // Clear invalid input
        }
    }
}
