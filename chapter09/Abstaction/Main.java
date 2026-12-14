package chapter09.Abstaction;

public class Main {
    public static void main(String[] args) {
        Car c1 = new Tata("nano", 100, 600.000);
        c1.carSpeed();
        c1.carMilage();
        c1.carBrand();
    }
}

abstract class Car{

    String brand;
    int milage;
    double speed;

    Car(String brand, int milage, double speed){
        this.brand = brand;
        this.milage = milage;
        this.speed = speed;
    }

    void carSpeed(){
        System.out.println("Car speed is " + this.speed);
    }; // when we want common method for all the write its ones use multiple times for this use normal method
    
    abstract void carMilage();

    abstract void carBrand();

}

class Tata extends Car{
    Tata(String brand, int milage, double speed){
        super(brand, milage, speed);
    }
    void carMilage(){
        System.out.println("Car milage is " + this.milage);
    }
    void carBrand(){
        System.out.println("Car brand is : " + this.brand);
    }
}
