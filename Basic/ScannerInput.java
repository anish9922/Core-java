import  java.util.*;
public class ScannerInput {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter ticket ID: "); 
        String ticketId = s.nextLine(); 
        System.out.println("Enter hours open: ");
        
        int hoursOpen = s.nextInt();
        double days = hoursOpen / 24.0;
        System.out.println("Ticket " + ticketId + " has been open for " + days + " days.");
        System.out.println("Enter priority: "); 
        int priority = s.nextInt(); 
        System.out.println( "Ticket " + ticketId + " has priority P" + priority ); 
        s.close();
    }
}
