package chapter09.fieldMethodConstructors;

public class FieldConstMethod{

    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();

        s1.name = "Ram";
        s1.marks = 100;
        // s1.id = 101; not able to do it
        System.out.println(Student.count);

        ClassRoom c1 = new ClassRoom(01, "Dsa");
        c1.display();

    }

    

}

class Student{
    String name; // field
    int marks;   //field

    static int count; //static we used it in as a class not as a instance member
    final int id  = 101 ; // only ones initialization

    void study(){
        System.out.println("final Id :" + id);
    }
}

class ClassRoom{
    int no;
    String name;

    ClassRoom(int no, String name){
        this.no = no;
        this.name = name;
    }

    void display(){
        System.out.println("Classroom No : " + this.no);
        System.out.println("Classroom name : " + this.name);
    }
}