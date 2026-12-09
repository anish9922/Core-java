package Polymorphism;

public class TicketSearch {

    // 1. Search using Ticket ID
    void searchTicket(int ticketId) {
        System.out.println("Searching ticket by ID: " + ticketId);
    }

    // 2. Search using Priority
    void searchTicket(String priority) {
        System.out.println("Searching tickets with priority: " + priority);
    }

    // 3. Search using Application and Status
    void searchTicket(String application, String status) {
        System.out.println(
                "Searching tickets for Application: "
                        + application
                        + ", Status: "
                        + status);
    }

    public static void main(String[] args) {

        TicketSearch search = new TicketSearch();

        search.searchTicket(101);
        search.searchTicket("P1");
        search.searchTicket("PaymentService", "OPEN");
    }
}