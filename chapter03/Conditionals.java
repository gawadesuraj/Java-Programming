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


        // Switch Statement

        String signal = "red";

        switch(signal){
            case "red" :
                System.out.println("Stop");
                break;
            case "yellow" :
                System.out.println("hold");
                break;
            case "green" :
                System.out.println("Go");
                break;
            default :
                System.out.println("Hold until occure any color");
                break;
        }
    }

   
}
