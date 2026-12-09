package LambdaExpression;

// Example Without Lambda 
// Suppose we want to print all ticket IDs. 
// import java.util.ArrayList; 
// import java.util.List; 
// public class LambdaDemo { 
// public static void main(String[] args) { 
//  List<String> tickets = new ArrayList<>(); 
//  tickets.add("INC101"); 
//  tickets.add("INC102"); 
//  tickets.add("INC103"); 
//  for (String ticket : tickets) { 
//  System.out.println(ticket); 
//  } 
//  } 
// } 
 
// Same Example Using Lambda 
import java.util.ArrayList; 
import java.util.List; 
public class LambdaDemo { 
 public static void main(String[] args) { 
List<String> tickets = new ArrayList<>(); 
tickets.add("INC101"); 
 tickets.add("INC102"); 
 tickets.add("INC103"); 
 tickets.forEach(ticket -> System.out.println(ticket)); 
} 
} 

