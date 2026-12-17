package chapter09.Interfaces;

public class Main {
    public static void main(String[] args) {
        
    }
}

interface Payment {
    // Implicitly public, static, final
    double MAX_LIMIT = 100000.0; 

    // Implicitly public and abstract
    void pay(double amount); 

    // Optional default method (Java 8+)
    default void printReceipt() {
        System.out.println("Payment processed.");
    }
    
    //can be use the static method
    static void PaymentInfo(){
        System.out.println("Provide multiple payment support");
    }
}

class UpiPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " via UPI.");
    }
}

class CardPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " via Card.");
    }
}

