package LambdasStreams;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class StreamLab {

    public static void main(String[] args) {

        List<Ticket> tickets = Arrays.asList(
                new Ticket("INC-1001", "P1", 2,
                        LocalDateTime.now().minusHours(5)),
                new Ticket("INC-1002", "P2", 4,
                        LocalDateTime.now().plusHours(2)),
                new Ticket("INC-1003", "P1", 1,
                        LocalDateTime.now().minusHours(1)),
                new Ticket("INC-1004", "P3", 6,
                        LocalDateTime.now().plusHours(5))
        );

        // Task 1: P1 Ticket IDs
        List<String> p1Ids = tickets.stream()
                .filter(t -> t.priority.equals("P1"))
                .map(Ticket::getId)
                .sorted()
                .collect(Collectors.toList());

        System.out.println("P1 Tickets: " + p1Ids);

        // Task 2: Count by Priority
        Map<String, Long> countByPriority = tickets.stream()
                .collect(Collectors.groupingBy(
                        t -> t.priority,
                        Collectors.counting()));

        System.out.println("Count By Priority: "
                + countByPriority);

        // Task 3: Average SLA Hours
        double avgSla = tickets.stream()
                .mapToInt(t -> t.slaHours)
                .average()
                .orElse(0);

        System.out.println("Average SLA: " + avgSla);

        // Task 4: Any Breached Ticket
        boolean breached = anyBreached(
                tickets,
                LocalDateTime.now());

        System.out.println("Any Breached: " + breached);
    }

    static boolean anyBreached(
            List<Ticket> tickets,
            LocalDateTime now) {

        return tickets.stream()
                .anyMatch(t -> t.dueTime.isBefore(now));
    }
}

class Ticket {

    String id;
    String priority;
    int slaHours;
    LocalDateTime dueTime;

    Ticket(String id, String priority,
           int slaHours, LocalDateTime dueTime) {

        this.id = id;
        this.priority = priority;
        this.slaHours = slaHours;
        this.dueTime = dueTime;
    }

    public String getId() {
        return id;
    }
}