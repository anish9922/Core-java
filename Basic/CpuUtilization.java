package Basic;
import java.util.*;;
public class CpuUtilization {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("Enter CPU Utilization %: ");
        int cpu = s.nextInt();

        if (cpu <= 60) {
            System.out.println("Application is working as per expectation");
        } else {
            System.out.println("CPU crossed 60%, Enter CPU Uilization after 20 seconds: ");

            int cpuAfter20Sec = s.nextInt();

            if (cpuAfter20Sec >= 60) {
                System.out.println("Application needs to be observed");
            } else if (cpuAfter20Sec <=60 ){
                System.out.println("Application is working as per expectation");
            } else {
                System.out.println("An incident should be raised against application behavior");
            }
        }
        s.close();
    }
}
