package chapter03;

public class Conditionals {
    public static void main(String[] args) {
        int a = 10;
        if(a > 10){
            System.out.println("a is greater");
        }
        else{
            System.out.println("a is smaller");
        }
         String signals = "Red";

        if(signals.equals("Green")){
            System.out.println("Return false");
        }
        else if(signals.equals("Red")){
            System.out.println("Return true");
        }
    }

   
}
