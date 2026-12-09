package Encapsulation;

public class TicketDemo {

    public static void main(String[] args) {

        Ticket ticket = new Ticket(
                "INC1001",
                "PaymentService",
                "P1",
                "OPEN");

        ticket.displayTicket();

        ticket.setPriority("P2");
        ticket.setStatus("IN_PROGRESS");

        ticket.displayTicket();

        ticket.setPriority("P5");

        System.out.println("Current Priority: P" + ticket.getPriority());
    }
}