package Polymorphism;
class Incident_Poly {

    String incidentId;
    String applicationName;

    Incident_Poly(String incidentId, String applicationName) {
        this.incidentId = incidentId;
        this.applicationName = applicationName;
    }

    void investigate() {
        System.out.println("Investigating incident...");
    }
}

// Application Incident
class ApplicationIncident extends Incident_Poly {

    String error;

    ApplicationIncident(String incidentId, String applicationName, String error) {
        super(incidentId, applicationName);
        this.error = error;
    }

    @Override
    void investigate() {

        System.out.println("\nIncident ID: " + incidentId);
        System.out.println("Application Name: " + applicationName);
        System.out.println("Incident Type: Application Incident");

        if (error.contains("NullPointerException")) {
            System.out.println("Check object initialization and application code.");
        } else if (error.toLowerCase().contains("timeout")) {
            System.out.println("Check application response time and dependent services.");
        } else {
            System.out.println("Review application logs.");
        }
    }
}

// Database Incident
class DatabaseIncident extends Incident_Poly {

    boolean disconnected;

    DatabaseIncident(String incidentId, String applicationName, boolean disconnected) {
        super(incidentId, applicationName);
        this.disconnected = disconnected;
    }

    @Override
    void investigate() {

        System.out.println("\nIncident ID: " + incidentId);
        System.out.println("Application Name: " + applicationName);
        System.out.println("Incident Type: Database Incident");

        if (disconnected) {
            System.out.println("Check database connectivity and server availability.");
        } else {
            System.out.println("Check database queries and performance.");
        }
    }
}

// Network Incident
class NetworkIncident extends Incident_Poly {

    int latency;

    NetworkIncident(String incidentId, String applicationName, int latency) {
        super(incidentId, applicationName);
        this.latency = latency;
    }

    @Override
    void investigate() {

        System.out.println("\nIncident ID: " + incidentId);
        System.out.println("Application Name: " + applicationName);
        System.out.println("Incident Type: Network Incident");

        if (latency >= 500) {
            System.out.println("CRITICAL: Investigate network latency.");
        } else if (latency >= 200) {
            System.out.println("WARNING: Monitor network performance.");
        } else {
            System.out.println("Network performance normal.");
        }
    }
}


