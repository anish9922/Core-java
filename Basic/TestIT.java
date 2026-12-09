import  java.util.*;;
public class TestIT {
    public static void main(String[] args) {
        System.out.println("Enter hours open: ");
        Scanner s = new Scanner(System.in);
        String input = s.nextLine();
        int hoursOpen = Integer.parseInt(input);

        double days = hoursOpen / 24.0;
        System.out.println("Days open: " + days);
        s.close();
    }
}
