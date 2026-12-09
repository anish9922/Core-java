package Arrays;

public class responseTime {
    public static void main(String[] args) {

        int[] responseTimes = {1200, 3500, 800, 5200, 2100, 6500, 900};

        int below2000 = 0;
        int between2000And4999 = 0;
        int above5000 = 0;

        int max = responseTimes[0];
        int min = responseTimes[0];

        int sum = 0;
        boolean exceeded6000 = false;

        for (int time : responseTimes) {

            if (time < 2000) {
                below2000++;
            } else if (time >= 2000 && time <= 4999) {
                between2000And4999++;
            } else {
                above5000++;
            }

            if (time > max) {
                max = time;
            }

            if (time < min) {
                min = time;
            }

            sum += time;

            if (time > 6000) {
                exceeded6000 = true;
            }
        }

        double average = (double) sum / responseTimes.length;

        System.out.println("Requests below 2000 ms: " + below2000);
        System.out.println("Requests between 2000 and 4999 ms: " + between2000And4999);
        System.out.println("Requests >= 5000 ms: " + above5000);
        System.out.println("Maximum response time: " + max);
        System.out.println("Minimum response time: " + min);
        System.out.println("Average response time: " + average);
        System.out.println("Any response exceeded 6000 ms? " + exceeded6000);
    }
}