package ExceptionHandeling;

import  java.io.FileReader;
import java.io.IOException; 
public class CheckedExceptionDemo {
    public static void main(String[] args) {
        try {
            FileReader reader = new FileReader("application.log"); 
            System.out.println("File opened successfully"); 
        } catch (IOException e) {
            System.out.println("File operation failed"); 
            System.out.println(e.getMessage()); 

        }
    }
}
