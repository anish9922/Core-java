package StringClass;

public class TicketID {
    public static void main(String[] args) {
        
        String[] tickets = {
                "INC-2026-12345", 
                "INC-2025-54321", 
                "inc-19-12345", 
                "INC-2035-12345", 
                "INC-2026-12A45", 
                "REQ-2026-12345", 
                "INC-2026-1234", 
                "INC-2026-99999"
        };

        for (String ticket : tickets) {
            ticket = ticket.trim();

            if (ticket.isBlank()) {
                System.out.println("INVALID: Blan Ticket ID");

                continue;
            }

            if (!ticket.toUpperCase().startsWith("INC-")) {
                System.out.println(ticket + " --> INVALID (Must start with INC-)");

                continue;
            }

            //•	It must have exactly three parts separated by -. 
            String[] parts = ticket.toUpperCase().split("-");

            if (parts.length !=3 ) {
                System.out.println(ticket + " --> INVALID (Wrong format)");
                
                continue;
            }

            if (!parts[0].equals("INC")) {
                System.out.println(ticket + " --> INVALID (Ticket type)");

                continue;
            }

            if (parts[1].length() !=4) {
                System.out.println(ticket + " --> INVALID (Year must be 4 digits)");
                continue;
            }

            //•	No letters or special symbols are allowed in the year or number. 
            boolean validYearDigits = true;
            for(int i = 0; i < parts[1].length(); i++){
                if (!Character.isDigit(parts[1].charAt(i))) {
                    validYearDigits = false;
                }
            }

            if (!validYearDigits) {
                System.out.println(ticket + " --> INVALID (Year contains non-digits)");
                
                continue;
            }

            //•	The year must be between 2020 and 2030. 

            int year = Integer.parseInt(parts[1]);

            if (year < 2020 || year > 2030) {
                System.out.println(ticket + " --> INVALID (Year out of range)");

                continue;
            }

            //•	The third part must contain exactly five digits. 
            if (parts[2].length() != 5) {
                System.out.println(ticket + " -> INVALID (Ticket number must be 5 digits)");
                continue;
            }

            boolean validNumber = true;

            for (int i = 0; i < parts[2].length(); i++) {
                if (!Character.isDigit(parts[2].charAt(i))) {
                    validNumber = false;
                }
            }

            if (!validNumber) {
                System.out.println(ticket + " -> INVALID (Ticket number contains letters)");
                continue;
            }

            System.out.println(ticket + " -> VALID");
        }
    }
}