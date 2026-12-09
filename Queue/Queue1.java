package Queue;

import java.util.ArrayDeque;
import java.util.Queue;

public class Queue1 {
    public static void main(String[] args) {

        Queue<String> tickets = new ArrayDeque<>();

        tickets.offer("INC101");
        tickets.offer("INC102");
        tickets.offer("INC103");

        System.out.println("Next Ticket: " + tickets.peek());

        while (!tickets.isEmpty()) {
            System.out.println("Processing: " + tickets.poll());
        }
    }
}
