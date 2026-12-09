package Queue;
// import java.io.FileReader;
 
// public class ProductionLogReader {
 
//     public static void main(String[] args) throws Exception {
 
//         FileReader logFile = new FileReader("C:\\Users\\mavare\\OneDrive - Capgemini\\Desktop\\Application Logs.tx");
 
//         System.out.println("Application Log Opened Successfully");
//     }
// }
 
 
 
 
import java.io.FileReader;
import java.io.FileNotFoundException;
 
public class ProductionLogReader {
 
    public static void main(String[] args) {
 
        try {
 
            FileReader logFile = new FileReader(
                    "C:\\Users\\mavare\\OneDrive - Capgemini\\Desktop\\Application Logs.txt");
 
            System.out.println("Application Log Opened Successfully");
 
        } catch (FileNotFoundException e) {
 
            System.out.println("Log File Not Found");
        }
 
        System.out.println("Application Monitoring Completed");
    }
}
