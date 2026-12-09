public class Retries {
    public static void main(String[] args) {

        int waitTime = 1;

        for (int attempt = 1; attempt <= 5; attempt++) {
            System.out.println("Retry Attempt " + attempt +
                               " - Wait Time: " + waitTime + " seconds");
            waitTime = waitTime * 2;
        }
    }
}