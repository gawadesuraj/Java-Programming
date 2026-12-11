package chapter09.fieldMethodConstructors;

public class FieldConstMethod{

    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();

        s1.name = "Ram";
        s1.marks = 100;
        // s1.id = 101; not able to do it
        System.out.println(Student.count);
    }

    

}

class Student{
    String name; // field
    int marks;   //field

    static int count; //static we used it in as a class not as a instance member
    final int id  = 101 ; // only ones initialization

    void study(){
        System.out.println("")
    }
}