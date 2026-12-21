package chapter11.throwkeyword;

public class Main {
    public static void main(String[] args) {
        int i = 12;
        int j = 0;
        int num[] = new int[5];
        try {
            
            int ans = i / j;
            //used to throw an exception by manually or can be send by user
            if(j == 0){
               throw new ArithmeticException("DOnt use 0 divede by");

            }
            System.out.println(num[j]);
            if(j > num.length){
                throw new ArithmaticException("enter valid index and check again by entering valid index");
            }
        }
        catch (Exception e) {
            // TODO: handle exception
            System.out.println("Handle an exception");
        }
    }
}

class ArithmaticException extends Exception{
    public ArithmaticException(String e){
        super(e);
    }
}
