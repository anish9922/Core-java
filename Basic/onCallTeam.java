import java.util.Scanner;

public class onCallTeam {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter day number (1-7): ");
        int day = sc.nextInt();

        switch (day) {
            case 1:
                System.out.println("Monday On-Call: Rahul");
                break;

            case 2:
                System.out.println("Tuesday On-Call: Priya");
                break;

            case 3:
                System.out.println("Wednesday On-Call: Amit");
                break;

            case 4:
                System.out.println("Thursday On-Call: Neha");
                break;

            case 5:
                System.out.println("Friday On-Call: Karan");
                break;

            case 6:
                System.out.println("Saturday On-Call: Sneha");
                break;

            case 7:
                System.out.println("Sunday On-Call: Arjun");
                break;

            default:
                System.out.println("Invalid day number! Please enter 1 to 7.");
        }

        sc.close();
    }
}