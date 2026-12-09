package LambdaExpression;

import java.util.ArrayList;

public class ResponseTimeSort {
    public static void main(String[] args) {

        ArrayList<Integer> responseTimes = new ArrayList<>();

        responseTimes.add(1200);
        responseTimes.add(3500);
        responseTimes.add(800);
        responseTimes.add(5200);

        System.out.println("Before Sorting: " + responseTimes);

        // Lambda expression for descending sorting
        responseTimes.sort((a, b) -> b.compareTo(a));

        System.out.println("After Sorting (Descending): " + responseTimes);
    }
}
