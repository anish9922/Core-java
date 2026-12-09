package GenericCollection;

import java.util.HashSet;

public class ErrorCodes {
    public static void main(String[] args) {

        HashSet<String> errors = new HashSet<>();

        errors.add("DB001");
        errors.add("API500");
        errors.add("DB001");
        errors.add("TIMEOUT");

        System.out.println("Unique Error Codes:");

        for (String error : errors) {
            System.out.println(error);
        }
    }
}
