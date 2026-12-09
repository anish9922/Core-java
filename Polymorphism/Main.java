package Polymorphism;


public class Main {

     public static void main(String[] args) {

        Incident_Poly i1 = new ApplicationIncident(
                "INC101",
                "PaymentService",
                "NullPointerException");

        Incident_Poly i2 = new DatabaseIncident(
                "INC102",
                "OrderService",
                true);

        Incident_Poly i3 = new NetworkIncident(
                "INC103",
                "BankingApp",
                300);

        i1.investigate();
        i2.investigate();
        i3.investigate();
    }
}