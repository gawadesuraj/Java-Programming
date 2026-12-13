package chapter09.Encapsulation;

public class Main {
    public static void main(String[] args) {
         BankAccount user1= new BankAccount();
         user1.uname = "Akash";
         //user1.accNo = "12834783"; // Not Accessible outside beacuase of private 
         // user1.balance = 12.000   // avoiding direct access

         user1.setter("12345678", 1200); //access indirectly using the method

        user1.getter();//access indirectly


        
    }
}

class BankAccount{
    String uname;
    private String accNo;
    private double balance; // wrapping in single entity here is class

    void setter(String accNO, double balance){
        this.accNo = accNO;
        this.balance = balance;
    }

    void getter(){
        System.out.println("Account No : " + this.uname);
        System.out.println("Account No : " + this.accNo);
        System.out.println("Account No : " + this.balance);

    }
}
