public class HelpDesk {
    public static void main(String[] args) {

        // if / else if / else: classify queue load
        int open = 7;
        if (open < 5) {
            System.out.println("Queue overloaded");
        } else if (open > 5) {
            System.out.println("Queue busy");
        } else {
            System.out.println("Queue normal");
        }

        // switch expression (Java 14+): SLA hours by priority
        String priority = "HIGH";

        int slaHours = switch (priority) {
            case "CRITICAL" -> 4;
            case "HIGH" -> 8;
            case "MEDIUM" -> 24;
            default -> 72;
        };

        System.out.println("SLA hours: " + slaHours);

        // for: fixed number of iterations
        for (int i = 1; i <= 3; i++) {
            System.out.println("Reminder " + i);
        }

        // while: condition tested before each pass
        int attempts = 0;
        while (attempts < 3) {
            attempts++;
        }

        // do-while: body executes at least once
        int retries = 0;
        do {
            retries++;
            System.out.println("Connection attempt " + retries);
        } while (retries < 3);

        // continue skips invalid ids; break stops at the sentinel
        int[] ids = {101, 102, -1, 104, 105};

        for (int id : ids) {
            if (id < 0)
                continue;
            else if (id == 105)
                break;

            System.out.println("Processing ticket " + id);
        }
    }
}