package Collection;

import java.util.*;
public class HasSetError2 {

    public static void main(String[] args) {

        // Create HashSet to store unique server names
        HashSet<String> servers = new HashSet<>();

        // Add servers and identify duplicates
        String[] serverList = {
            "PROD-APP-01",
            "PROD-DB-01",
            "QA-APP-01",
            "PROD-APP-01",
            "DEV-SERVER-01",
            "QA-APP-01",
            "PROD-WEB-01"
        };

        System.out.println("Adding Servers:");

        for (String server : serverList) {
            if (servers.add(server)) {
                System.out.println(server + " added successfully.");
            } else {
                System.out.println(server + " is a duplicate server.");
            }
        }

        // Display unique servers
        System.out.println("\nUnique Servers:");
        System.out.println(servers);

        // Check whether a particular server exists
        String searchServer = "PROD-DB-01";
        System.out.println(
            "\nDoes " + searchServer + " exist? "
            + servers.contains(searchServer)
        );

        // Remove a decommissioned server
        servers.remove("DEV-SERVER-01");
        System.out.println("\nAfter removing DEV-SERVER-01:");
        System.out.println(servers);

        // Add a new server
        servers.add("PROD-API-01");
        System.out.println("\nAfter adding PROD-API-01:");
        System.out.println(servers);

        // Display total unique servers
        System.out.println(
            "\nTotal Unique Servers: " + servers.size()
        );

        // Display server names starting with PROD
        System.out.println("\nServers starting with PROD:");

        for (String server : servers) {
            if (server.startsWith("PROD")) {
                System.out.println(server);
            }
        }

        // Sort and display servers alphabetically
        ArrayList<String> sortedServers =
            new ArrayList<>(servers);

        Collections.sort(sortedServers);

        System.out.println("\nServers in Alphabetical Order:");
        for (String server : sortedServers) {
            System.out.println(server);
        }
    }
}