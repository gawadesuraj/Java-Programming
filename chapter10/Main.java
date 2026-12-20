package chapter10;

public class Main {
    
    public static void main(String[] args) {
        
        //actual code is below shown but it is not create A object its create inner object and internally implents A interface
        // A obj = new A(){
            //     public int add(int i, int j){
            //         return i + j;
            //     }
            // }
        //lambda Expression 
        // its only work with functional interface
        A obj = (i, j) -> i + j;
        

        int addition = obj.add(7, 5);
        System.out.println("addition is :" + addition);

        
    }
}
//this are anotations
@FunctionalInterface
interface A{
    int add(int i, int j);
}
