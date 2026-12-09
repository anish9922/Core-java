package ExceptionHandeling;

// public class ExceptionDemo {
//     public static void main(String[] args) {
//         int a = 100;
//         int b = 0;
//         int result = a / b;
//         System.out.println("Result: " + result);
//         System.out.println("Program Completed");
//     }
// }
public class ExceptionDemo {
    public static void main(String[] args) {

        int a = 100;
        int b = 0;

        try {
            int result = a / b;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }

        System.out.println("Program completed");
    }
}