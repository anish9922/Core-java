package Collection;
import java.util.TreeMap;

public class TreeMap1 {
    public static void main(String[] args) {
        String[] errors = {
                "DatabaseTimeout",
                "NullPointerException",
                "DatabaseTimeout",
                "ConnectionRefused",
                "DatabaseTimeout",
                "NullPointerException"
        };
        TreeMap<String, Integer> errorCount = new TreeMap<>();
        for (String error : errors) {
            if (errorCount.containsKey(error)) {
                errorCount.put(error, errorCount.get(error) + 1);
            } else {
                errorCount.put(error, 1);
            }
        }
        System.out.println("Error Frequencies:"); 
        for (String error : errorCount.keySet()) {
            System.out.println(error + " : " + errorCount.get(error));
        }
    }
}