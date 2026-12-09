package Collection;
import java.util.HashMap;
public class HasMap1 {
    public static void main(String[] args) {

        HashMap<String, String> tickets = new HashMap<>();

        tickets.put("INC101", "P1");
        tickets.put("INC102", "P2");
        tickets.put("INC103", "P1");

        System.out.println("Tickets: " + tickets);

        // Retrieve value using key
        System.out.println(
                "INC101 Priority: " + tickets.get("INC101")
        );

        // Update existing value
        tickets.put("INC102", "P1");

        // Check key
        System.out.println(
                "INC103 Exists: " + tickets.containsKey("INC103")
        );

        // Remove entry
        tickets.remove("INC103");

        System.out.println("Total Tickets: " + tickets.size());
    }
}

