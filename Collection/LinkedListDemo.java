package Collection;
import java.util.LinkedList;

public class LinkedListDemo {

    public static void main(String[] args) {

        LinkedList<String> incidents = new LinkedList<>();

        incidents.add("INC101");
        incidents.add("INC102");
        incidents.add("INC103");

        incidents.addFirst("INC100");
        incidents.addLast("INC104");

        System.out.println(incidents);

        incidents.removeFirst();

        System.out.println(incidents);
    }
}
