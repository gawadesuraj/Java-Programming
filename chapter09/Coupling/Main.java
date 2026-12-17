package chapter09.Coupling;

public class Main {
    public static void main(String[] args) {
        
    }
    
}

class Bikes{
    String brand;
    void start(){
        System.out.println("Bike Start....");
    }
}
//tight coupling
//If tomorrow you want to go by Car instead of Bike, you must edit the Person class. Person and Bike are stuck together (tightly coupled).

class Persons {
    // Glued to Bike only
    Bikes ride = new Bikes();

    void goToOffice() {
        ride.start();
    }
}


//Loose Coupling
//Now you can pass new Person(new Bike()) today and new Person(new Car()) tomorrow. You never touch a single line inside Person.


interface Vehicle {
    void start();
}

class Bike implements Vehicle {
    public void start() { System.out.println("Bike started"); }
}

class Car implements Vehicle {
    public void start() { System.out.println("Car started"); }
}

class Person {
    Vehicle ride; // Just the socket

    Person(Vehicle ride) {
        this.ride = ride; // Plug in Bike or Car from outside
    }

    void goToOffice() {
        ride.start();
    }
}

