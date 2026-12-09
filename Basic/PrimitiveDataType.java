public class PrimitiveDataType {
    public static void main(String[] args) {
        // int ticketCount = 10; 
        // double responseTime = 2.5; 
        // boolean applicationUp = true; 
        // char severity = 'S'; 
        // String applicationName = "PaymentService"; 
        // int failedRequests = 10; 
        // double cpuUsage = 82.5; 
        // boolean databaseAvailable = false; 
        // String errorCode = "DB001"; 

        // System.out.println("ticketCount = " + ticketCount);
        // System.out.println("responseTime = " + responseTime);
        // System.out.println("applicationUp = " + applicationUp);
        // System.out.println("severity = " + severity);
        // System.out.println("applicationName = " + applicationName);
        // System.out.println("failedRequests = " + failedRequests);
        // System.out.println("cpuUsage = " + cpuUsage);
        // System.out.println("databaseAvailable = " + databaseAvailable);
        // System.out.println("errorCode = " + errorCode);

        String ticket_ID = "tc01";
        int ticketCount = 11;
        int hours_open = 55;
        double average_resolution = 4.8;
        char severity = 'H';
        boolean applicationStatus = true;

        // System.out.println("ticket_ID = " + ticket_ID);
        // System.out.println("ticketCount = " + ticketCount);
        // System.out.println("hours_open = " + hours_open);
        // System.out.println("average_resolution = " + average_resolution);
        // System.out.println("severity = " + severity);
        // System.out.println("applicationStatus = " + applicationStatus);

        System.out.printf("ticket_ID = " + ticket_ID 
                            +"ticketCount = " + ticketCount 
                            + ", hours_open = " + hours_open 
                            + ", average_resolution = " + average_resolution 
                            + ", severity = " + severity
                            + ", applicationStatus = " + applicationStatus
        );
    }
}
