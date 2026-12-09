package Collection;

import java.util.HashSet;

public class HashSetError {

    public static void main(String[] args) {

        HashSet<String> errors = new HashSet<>();

        errors.add("DB001");
        errors.add("API500");
        errors.add("DB001");
        errors.add("TIMEOUT");
        errors.add("API500");

        System.out.println("Unique Errors: " + errors);
        System.out.println("Total Unique Errors: " + errors.size());

        System.out.println(
            "Database Error Exists: " + errors.contains("DB001")
        );
    }
}