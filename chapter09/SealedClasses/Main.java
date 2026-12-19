package chapter09.SealedClasses;

public class Main {
    public static void main(String[] args) {

        UpiPayment upi = new UpiPayment();
        upi.pay(20000.00);
        
        WalletPayment wpay = new WalletPayment();
        wpay.pay(2000.00);
        

        
        
    }
}

sealed interface Payment permits UpiPayment, CardPayment, WalletPayment {
    void pay(double amount);
}

// 1. final: nobody can extend UpiPayment further
final class UpiPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Paid " + amount + " via UPI");
    }
}

// 2. sealed: still restricts its own children
sealed class CardPayment implements Payment permits CreditCard, DebitCard {
    public void pay(double amount) {
        System.out.println("Paid " + amount + " via Card");
    }
}

final class CreditCard extends CardPayment {}
final class DebitCard extends CardPayment {}

// 3. non-sealed: re-opens inheritance so any class can extend WalletPayment
non-sealed class WalletPayment implements Payment {
    public void pay(double amount) {
        System.out.println("Paid " + amount + " via Wallet");
    }
}
// sealed interface Payment permits UpiPayment, WalletPayment {
//     void pay(double amount);
// }

// Closed branch: nobody can extend UpiPayment
// final class UpiPayment implements Payment {
//     public void pay(double amount) {
//         System.out.println("Paid " + amount + " via UPI");
//     }
// }

//  Re-opened branch: any class anywhere can now extend WalletPayment
// non-sealed class WalletPayment implements Payment {
//     public void pay(double amount) {
//         System.out.println("Paid " + amount + " via Wallet");
//     }
// }

// // Valid even though PaytmWallet is NOT in Payment's permits list
// class PaytmWallet extends WalletPayment {
//     @Override
//     public void pay(double amount) {
//         System.out.println("Paid " + amount + " via Paytm Wallet");
//     }
// }
