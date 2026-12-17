package chapter09.finalKeyword;


public class Main {
 public static void main(String[] args) {
     final Student st = new Student("Rohan", 101);
        st.name = "Amit";    // Allowed: name is not final
        // st.rollNo = 102;  // Compile error: rollNo is final
        // st = new Student("Neha", 103); // Compile error: st is final

        GradStudent gs = new GradStudent();
        gs.printCollege(); // Allowed: prints "ABC Engineering College"
 }   
}
//final class Student {} not able to extends or inherits
class Student {
    final String collage = "Patana";
    String name;
    int rollno;
    Student() {}

    Student(String name, int rollno){
        this.rollno = rollno;
        this.name = name;
    }

    final void printCollege() {
        System.out.println("ABC Engineering College");
    }
    
} 

class GradStudent extends Student {

    // Compile error: printCollege() in GradStudent cannot override printCollege() in Student
    // void printCollege() {
    //     System.out.println("Other College");
    // }
}