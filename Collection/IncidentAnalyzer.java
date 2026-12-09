package Collection;
    // import java.util.ArrayList;
    // import java.util.HashMap;
    // import java.util.HashSet;
    import java.util.*;;
public class IncidentAnalyzer {
    //Practical Lab: Production Incident Analyzer 
    public static void main(String[] args) {

        String[] incidents = {
                "INC101:P1:PaymentService",
                "INC102:P2:OrderService",
                "INC103:P1:PaymentService",
                "INC104:P3:CustomerService",
                "INC105:P2:OrderService",
                "INC106:P1:PaymentService",
                "INC107:P2:CustomerService"
        };

        // 1. •	Stores all incident records in an ArrayList. 
        ArrayList<String> incidentList = new ArrayList<>();

        // 2. •	Extracts unique application names using a HashSet. 
        HashSet<String> applications = new HashSet<>();

        // 3. •	Counts incidents by priority using a HashMap. 
        HashMap<String, Integer> priorityCount = new HashMap<>();

        // 4. • Counts incidents by application using another HashMap. 
        HashMap<String, Integer> appCount = new HashMap<>();

        for (String incident : incidents) {

            incidentList.add(incident);

            String[] parts = incident.split(":");
            String priority = parts[1];
            String application = parts[2];

            // •	Extracts unique application names using a HashSet. 
            applications.add(application);

            //•	Counts incidents by priority using a HashMap
            if (priorityCount.containsKey(priority)) {
                priorityCount.put(priority,
                        priorityCount.get(priority) + 1);
            } else {
                priorityCount.put(priority, 1);
            }

            //•	Counts incidents by application using another HashMap. 
            if (appCount.containsKey(application)) {
                appCount.put(application,
                        appCount.get(application) + 1);
            } else {
                appCount.put(application, 1);
            }
        }

        System.out.println("===== All Incidents =====");
        System.out.println(incidentList);

        System.out.println("\n===== Unique Applications =====");
        System.out.println(applications);

        System.out.println("\n===== Incident Count By Priority =====");
        System.out.println(priorityCount);

        System.out.println("\n===== Incident Count By Application =====");
        System.out.println(appCount);

        System.out.println("\n===== P1 Incidents =====");
        for (String incident : incidentList) {
            if (incident.contains(":P1:")) {
                System.out.println(incident);
            }
        }

        // 6. Find application with highest incident count
        String maxApp = "";
        int maxCount = 0;

        for (String app : appCount.keySet()) {
            if (appCount.get(app) > maxCount) {
                maxCount = appCount.get(app);
                maxApp = app;
            }
        }

        System.out.println("\n===== Application With Highest Incident Count =====");
        System.out.println(maxApp + " : " + maxCount + " incidents");
    }
}

