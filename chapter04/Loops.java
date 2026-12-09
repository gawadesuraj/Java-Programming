package chapter04;

public class Loops {
    public static void main(String[] args) {
        //for loop
        for(int i = 0; i < 24; i++){
           //# System.out.println("no :" + i);
        }

        //while loops
        Boolean flag = true;
        while(flag){
            flag = false;
            System.out.println("1");
        }
        //do while

        int i = 0;
        do {
            System.out.println(i);
        } while (i++ < 5);
    }
}
