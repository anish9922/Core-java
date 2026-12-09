package ObjectClass;

public class server {
    String serverName;
    int cpuUsage;

    void chechHealth(){
        if (cpuUsage >= 90) {
            System.out.println("CRITICAL");
        }

        else if (cpuUsage >= 70) {
            System.out.println("WARNING");
        }

        else if (cpuUsage < 70) {
            System.out.println("HEALTHY");
        }
    }
}
