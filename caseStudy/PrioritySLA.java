package caseStudy;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class PrioritySLA {

    // Part A: Priority Classifier
    public static String classify(int impact, int urgency) {

        if (impact < 1 || impact > 3 || urgency < 1 || urgency > 3) {
            return "INVALID";
        }

        int sum = impact + urgency;

        if (sum == 2) {
            return "P1";
        } else if (sum == 3) {
            return "P2";
        } else if (sum == 4) {
            return "P3";
        } else {
            return "P4";
        }
    }

    // SLA Hours
    public static int slaHours(String priority) {

        switch (priority) {
            case "P1":
                return 4;
            case "P2":
                return 8;
            case "P3":
                return 24;
            case "P4":
                return 72;
            default:
                throw new IllegalArgumentException("Unknown Priority");
        }
    }

    // Calculate Due Time
    public static LocalDateTime dueTime(LocalDateTime raised,
                                        String priority) {

        return raised.plusHours(slaHours(priority));
    }

    // Check SLA Breach
    public static boolean isBreached(LocalDateTime raised,
                                     String priority,
                                     LocalDateTime now) {

        LocalDateTime due = dueTime(raised, priority);
        return now.isAfter(due);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input Impact and Urgency
        System.out.print("Enter Impact (1-3): ");
        int impact = sc.nextInt();

        System.out.print("Enter Urgency (1-3): ");
        int urgency = sc.nextInt();

        // Find Priority
        String priority = classify(impact, urgency);

        System.out.println("Priority = " + priority);

        if (priority.equals("INVALID")) {
            return;
        }

        // Ticket Raised Time
        LocalDateTime raised =
                LocalDateTime.of(2026, 3, 2, 9, 30);

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        // Calculate Due Time for the selected priority
        LocalDateTime due = dueTime(raised, priority);

        System.out.println("Raised Time : "
                + raised.format(formatter));

        System.out.println("Due Time    : "
                + due.format(formatter));

        // User enters current time
        System.out.println("\nEnter Current Time");

        System.out.print("Year : ");
        int year = sc.nextInt();

        if (year < 1000 || year > 9999) {
    System.out.println("Invalid Year! Enter a 4-digit year.");
    return;
        }

        System.out.print("Month : ");
        int month = sc.nextInt();

        System.out.print("Day : ");
        int day = sc.nextInt();

        System.out.print("Hour : ");
        int hour = sc.nextInt();

        System.out.print("Minute : ");
        int minute = sc.nextInt();

        LocalDateTime now =
                LocalDateTime.of(year, month, day, hour, minute);

        System.out.println("Current Time : "
                + now.format(formatter));

        boolean breached =
                isBreached(raised, priority, now);

        System.out.println("SLA Breached : "
                + breached );

        sc.close();
    }

}