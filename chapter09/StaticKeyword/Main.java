package chapter09.StaticKeyword;

public class Main {
    public static void main(String[] args) {
        
        Student s1 = new Student();
        s1.name = "Ram";
        s1.studentInfo();

        Student s2 = new Student();
        s2.name = "Sham";
        s2.studentInfo();
    
        Student.Collage = "IIT patana"; // static access using class name
        System.out.println("After collage name updation..!");
        s1.studentInfo();
        s2.studentInfo();

    }
}

class Student{
    static String Collage = "IIT Bombay"; // static keywords has shared memory with all object
    String name;

    
    void studentInfo(){
        System.out.println("Student Collage name : " + Collage);
        System.out.println("Student Name : " + name);
    }

    static void collageName(){
        System.out.println("Student Collage name is common for all student :" + Collage);
        // System.out.println("Student Name : " + name); this is not possible in static method
    }
    
}

