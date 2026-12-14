package chapter09.Polymorphisms;



public class main {
    public static void main(String[] args) {
        Animal dog = new Dog();
        Animal cat = new Cat();

        dog.sound();// method overriding types of Polymorphism
        cat.sound();// method overriding types of Polymorphism

        Animal[] animals = { //like that we use the polymorphism
            new Dog(),
            new Cat()
        };

        for(Animal animal: animals){
            animal.sound(); 
        }
    }

}

class Animal{
    void sound(){
        System.out.println("Animal Have its own sounds");
    }
}

class Dog extends Animal{
    @Override
    void sound(){
        System.out.println("Dogs Barks...!");
    }
}

class Cat extends Animal{
    @Override
    void sound(){
        System.out.println("Cats meows...!");
    }
}