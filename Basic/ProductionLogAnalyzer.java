public class ProductionLogAnalyzer {
    public static void main(String[] args) {
        String[] logs = {
            "INFO Application started",
            "INFO User login successful",
            "WARN CPU usage 82%",
            "ERROR Database connection failed",
            "WARN Response time high",
            "ERROR Payment service timeout",
            "ERROR NullPointerException",
            "INFO Retry started",
            "ERROR Database connection failed",
            "INFO Application recovered"
        };
        int infoCount = 0;
        int warnCount = 0;
        int errorCount = 0;
        for (int i = 0; i < logs.length; i++) {

            if (logs[i].startsWith("INFO")) {
                infoCount++;
            } else if (logs[i].startsWith("WARN")) {
                warnCount++;
            } else if (logs[i].startsWith("ERROR")) {
                errorCount++;
                System.out.println(logs[i]);
            }

            if (logs[i].contains("Application recovered")) {
                System.out.println("Recovery event detected");
            }
        }
        System.out.println("\nINFO Count: " + infoCount);
        System.out.println("WARN Count: " + warnCount);
        System.out.println("ERROR Count: " + errorCount);

        if (errorCount == 0) {
            System.out.println("Application Health: HEALTHY");
        } else if (errorCount <= 2) {
            System.out.println("Application Health: DEGRADED");
        } else {
            System.out.println("Application Health: CRITICAL");
        }
    }
}