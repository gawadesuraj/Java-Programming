package chapter09.Inheritance;

public class Main {
  public static void main(String[] args) {
        Dog d = new Dog();
        d.eat();
        d.bark();

        Animal a1 = new Animal();
        a1.eat();
        d.bark(); 
        Animal d2 = new Dog();
        d2.sound();
        
  }   
}

class Animal{

    Animal(){
        System.out.println("Animals are strong");
    }
    void eat(){
        System.out.println("Animal eat food through mouth...!");
    }
    void sound(){
         System.out.println("Animal Have its own sound feature...!");
    }
}

class Dog extends Animal{
    
    @Override
    void sound(){
        System.out.println("Dog sound is bhau bhau....!");
    }
    void bark(){
        System.out.println("Dog Barking...!");
       super.sound();
    }
    
}
// there Cover an method overriding