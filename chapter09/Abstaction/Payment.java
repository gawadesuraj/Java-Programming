package chapter09.Abstaction;

public class Payment {
    public static void main(String[] args) {
        
        Payments payment1 = new UPI(1000.00);
        payment1.pay();
        Payments payment2 = new Card(2000.00);
        payment2.pay();

    }
}

abstract class Payments{
    double amount;
    
    Payments(double amount){
        this.amount = amount;
    }
    abstract void pay();
}

class UPI extends Payments{
    UPI(double amount){
        super(amount);
    }
    @Override
    void pay(){
        System.out.println("Pay Amount ₹ :" + amount + "Using UPI..!"  );
    }
}

class Card extends Payments{
    Card(double amount){
        super(amount);
    }
    @Override
    void pay(){
        System.out.println("Pay Amount ₹ :" + amount + "Using Card..!"  );
    }
}

