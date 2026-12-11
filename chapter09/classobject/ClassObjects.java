package chapter09.classobject;

public class ClassObjects {
    public static void main(String args[]){
        Car c1 = new Car();
        Car c2 = new Car();

        c1.brand = "BMW";
        c2.brand = "Thar";

        c1.drive();
        c2.drive();

    }
}

class Car {
    String brand;
    String color;
    
    void drive(){
        System.out.println("I drive " + this.brand);
    }
}
