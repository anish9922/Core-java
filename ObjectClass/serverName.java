package ObjectClass;

public class serverName {
    public static void main(String[] args) {
        server s1 = new server();
        s1.serverName="Production-Server-01";
        s1.cpuUsage = 95;

        server s2 = new server();
        s2.serverName = "Production-Server-101";
        s2.cpuUsage = 75;

        server s3 = new server();
        s3.serverName = "Application-Server-01";
        s3.cpuUsage = 60;

        s1.chechHealth();
        s2.chechHealth();
        s3.chechHealth();
    }
}
