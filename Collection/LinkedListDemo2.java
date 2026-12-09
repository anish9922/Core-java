package Collection;

import java.util.LinkedList;

public class LinkedListDemo2 {
    public static void main(String[] args) {

        // Create LinkedList to store tickets
        LinkedList<String> tickets = new LinkedList<>();

        // Add five tickets
        tickets.add("INC101");
        tickets.add("INC102");
        tickets.add("INC103");
        tickets.add("INC104");
        tickets.add("INC105");

        System.out.println("Initial Tickets: " + tickets);

        // Add critical P1 ticket at the beginning
        tickets.addFirst("P1-INC100");
        System.out.println("\nAfter adding P1 ticket:");
        System.out.println(tickets);

        // Add new ticket at the end
        tickets.addLast("INC106");
        System.out.println("\nAfter adding new ticket at end:");
        System.out.println(tickets);

        // Display first and last tickets
        System.out.println("\nFirst Ticket: " + tickets.getFirst());
        System.out.println("Last Ticket: " + tickets.getLast());

        // Search for a specific ticket
        String searchTicket = "INC103";
        if (tickets.contains(searchTicket)) {
            System.out.println("\nTicket " + searchTicket + " found.");
        } else {
            System.out.println("\nTicket not found.");
        }

        // Update an existing ticket
        int index = tickets.indexOf("INC104");
        if (index != -1) {
            tickets.set(index, "INC104-Updated");
        }

        System.out.println("\nAfter updating INC104:");
        System.out.println(tickets);

        // Remove a resolved ticket
        tickets.remove("INC102");

        System.out.println("\nAfter removing resolved ticket INC102:");
        System.out.println(tickets);

        // Process first ticket from queue
        String processedTicket = tickets.removeFirst();

        System.out.println("\nProcessing Ticket: " + processedTicket);

        // Display remaining tickets and total count
        System.out.println("\nRemaining Tickets:");
        for (String ticket : tickets) {
            System.out.println(ticket);
        }

        System.out.println("\nTotal Remaining Tickets: " + tickets.size());
    }
}