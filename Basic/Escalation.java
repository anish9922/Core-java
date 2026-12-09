package Basic;
import java.util.Scanner;

public class Escalation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
            System.out.print("Enter hours open: ");
            int hoursOpen = sc.nextInt();

            if (hoursOpen >= 72) {
                System.out.println("Escalate to manager");
            } else if (hoursOpen >= 24 && hoursOpen <= 72) {
                System.out.println("Chase the assignee");
            } else {
                System.out.println("Within normal range");
            }
        

        sc.close();
    }
}