package Encapsulation;

public class Ticket {

    private final String ticketId;
    private String applicationName;
    private String priority;
    private String status;

    public Ticket(String ticketId, String applicationName, String priority, String status) {
        this.ticketId = ticketId;
        this.applicationName = applicationName;

        if (priority.equals("P1") || priority.equals("P2") ||
            priority.equals("P3") || priority.equals("P4")) {
            this.priority = priority;
        } else {
            this.priority = "P4";
        }

        if (status.equals("OPEN") ||
            status.equals("IN_PROGRESS") ||
            status.equals("CLOSED")) {
            this.status = status;
        } else {
            this.status = "OPEN";
        }
    }

    public String getTicketId() {
        return ticketId;
    }

    public String getApplicationName() {
        return applicationName;
    }

    public String getPriority() {
        return priority;
    }

    public String getStatus() {
        return status;
    }

    public void setPriority(String priority) {
        if (priority.equals("P1") || priority.equals("P2") ||
            priority.equals("P3") || priority.equals("P4")) {
            this.priority = priority;
        } else {
            System.out.println("Error: Priority must be between P1 and P4");
        }
    }

    public void setStatus(String status) {
        if (status.equals("OPEN") ||
            status.equals("IN_PROGRESS") ||
            status.equals("CLOSED")) {
            this.status = status;
        } else {
            System.out.println("Invalid Status");
        }
    }

    public void displayTicket() {
        System.out.println("Ticket ID: " + ticketId);
        System.out.println("Application: " + applicationName);
        System.out.println("Priority: " + priority);
        System.out.println("Status: " + status);
        System.out.println("----------------");
    }
}