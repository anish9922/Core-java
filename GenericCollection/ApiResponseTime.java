package GenericCollection;

import java.util.ArrayList;

public class ApiResponseTime {
    public static void main(String[] args) {
        ArrayList<Integer> responseTimes = new ArrayList<>();
        responseTimes.add(1200);
        responseTimes.add(3500);
        responseTimes.add(800);
        responseTimes.add(5200);

        for (Integer time : responseTimes) {
            System.out.println(time);
        }
    }
    
}
