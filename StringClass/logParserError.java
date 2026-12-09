package StringClass;
public class logParserError {
    public static void main(String[] args) {

        String[] logs = {
            "2026-12-02 10:15:20|INFO|PaymentService|Application started",
            "2026-12-02 10:16:10|ERROR|PaymentService|Database connection failed",
            "2026-12-02 10:17:45|WARN|OrderService|Response time is high",
            "2026-12-02 10:18:30|ERROR|OrderService|API timeout occurred",
            "2026-12-02 10:20:10|ERROR|PaymentService|Database connection failed",
            "2026-12-02 10:22:05|INFO|OrderService|Application recovered"
        };

        int infoCount = 0;
        int warnCount = 0;
        int errorCount = 0;
        int databaseErrors = 0;
        int timeoutErrors = 0;

        System.out.println("Error Logs:");

        for (String log : logs) {

            String[] parts = log.split("\\|");

            // Check for invalid log
            if (parts.length != 4) {
                System.out.println("Invalid Log: " + log);
                continue;
            }

            String timestamp = parts[0].trim();
            String level = parts[1].trim();
            String application = parts[2].trim();
            String message = parts[3].trim();

            // Count log levels
            if (level.equals("INFO")) {
                infoCount++;
            } else if (level.equals("WARN")) {
                warnCount++;
            } else if (level.equals("ERROR")) {
                errorCount++;

                // Print only error logs
                System.out.println(application + " -> " + message);

                // Database-related errors
                if (message.toLowerCase().contains("database")) {
                    databaseErrors++;
                }

                // Timeout-related errors
                if (message.toLowerCase().contains("timeout")) {
                    timeoutErrors++;
                }
            }
        }

        System.out.println("\nSummary");
        System.out.println("INFO Count = " + infoCount);
        System.out.println("WARN Count = " + warnCount);
        System.out.println("ERROR Count = " + errorCount);

        System.out.println("Database Errors = " + databaseErrors);
        System.out.println("Timeout Errors = " + timeoutErrors);

        // Production Health
        String health;

        if (errorCount == 0) {
            health = "HEALTHY";
        } else if (errorCount <= 2) {
            health = "DEGRADED";
        } else {
            health = "CRITICAL";
        }

        System.out.println("Production Health = " + health);
    }
}