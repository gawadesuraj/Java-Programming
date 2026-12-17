package chapter09.ObjectClass;

public class Main {
    public static void main(String[] args) {
        Student s = new Student();

        System.out.println( s.name.toString());
        System.out.println(s.toString());

        Student s1 = new Student();
        Student s2 = new Student();

        System.out.println(s1.equals(s2));
    }   
}

class Student{
    String name = "Akash";
    @Override // object method
    public String toString(){
        return "{ Name : " + name + "}";
    }
}