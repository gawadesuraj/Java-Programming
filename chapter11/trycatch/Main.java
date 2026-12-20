package chapter11.trycatch;

public class Main {
    public static void main(String[] args) {

        int nums[] = new int[5];
        try{
            int add = 100/0;
            System.out.println(nums[5]);

        } 
        catch(ArithmeticException e){
            System.out.println("Somthing went Wrong.. : " + e);
        
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array index is out of bound please check it");
        }
        catch(Exception e){
            System.out.println("Somthing went wrong");
        }
        finally{
            System.out.println(
                "Your code executed succefuly"
            );
        }

        System.out.println("Hellow java");
    }
}
