public class stretch {
    public static void main(String[] args) {
        int hoursOpen = 44;
        int slaHours = 24;

        double breachPercentage = hoursOpen * 100.0 / slaHours;

        System.out.println("SLA breach Percentage: " + breachPercentage + "%");
    }
}
