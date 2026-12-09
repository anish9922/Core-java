package Arrays;

public class AccessData {
       public static void main(String[] args) {

        String[] ticket = {"INC001", "INC002", "INC003"};
        String[] priority = {"P1", "P2", "P1"};
        String[] status = {"OPEN", "CLOSED", "OPEN"};

        // Access and print data
        for (int i = 0; i < ticket.length; i++) {
            System.out.println("Ticket: " + ticket[i]
                    + ", Priority: " + priority[i]
                    + ", Status: " + status[i]);
        }
}
}
