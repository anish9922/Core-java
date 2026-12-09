package Collection;

import java.util.TreeSet;

public class TreeSet2 {

    public static void main(String[] args) {

        // Create TreeSet to store unique response times
        TreeSet<Integer> responseTimes = new TreeSet<>();

        // Add response times (duplicates will be ignored)
        responseTimes.add(120);
        responseTimes.add(450);
        responseTimes.add(300);
        responseTimes.add(800);
        responseTimes.add(250);
        responseTimes.add(450);
        responseTimes.add(1000);
        responseTimes.add(120);

        // Display all response times (sorted automatically)
        System.out.println("Response Times (Ascending Order):");
        System.out.println(responseTimes);

        // Fastest and slowest response
        if (!responseTimes.isEmpty()) {
            System.out.println("\nFastest Response: "
                    + responseTimes.first() + " ms");
            System.out.println("Slowest Response: "
                    + responseTimes.last() + " ms");
        }

        // Threshold value
        int threshold = 400;

        System.out.println("\nThreshold: " + threshold + " ms");

        System.out.println("Lower than threshold: "
                + responseTimes.lower(threshold));

        System.out.println("Higher than threshold: "
                + responseTimes.higher(threshold));

        System.out.println("Floor of threshold: "
                + responseTimes.floor(threshold));

        System.out.println("Ceiling of threshold: "
                + responseTimes.ceiling(threshold));

        // Critical response times (> 500 ms)
        System.out.println("\nCritical Response Times (> 500 ms):");

        for (Integer time : responseTimes) {
            if (time > 500) {
                System.out.println(time + " ms");
            }
        }

        // Remove invalid response time record
        responseTimes.remove(1000);

        System.out.println("\nAfter Removing Invalid Record (1000 ms):");
        System.out.println(responseTimes);

        // Display response times in descending order
        System.out.println("\nResponse Times (Descending Order):");
        System.out.println(responseTimes.descendingSet());
    }
}