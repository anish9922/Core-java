package Collection;

import java.util.ArrayList;

public class TicketList {

    public static void main(String[] args) {

        ArrayList<String> tickets = new ArrayList<>();

        // Add tickets
        tickets.add("INC101");
        tickets.add("INC102");
        tickets.add("INC103");
        tickets.add("INC102");

        tickets.add("INC106");

        System.out.println("Tickets: " + tickets);

        // Access element
        System.out.println("First Ticket: " + tickets.get(0));

        // Update element
        tickets.set(0, "INC105");

        tickets.set(1, "INC106");

        // Remove element
        tickets.remove("INC103");

        // Check element
        System.out.println("INC101 exists: " + tickets.contains("INC101"));

        // Size of list
        System.out.println("Total Tickets: " + tickets.size());

        // Display all tickets
        for (String ticket : tickets) {
            System.out.println(ticket);
        }
    }
}