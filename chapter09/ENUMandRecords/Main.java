package chapter09.ENUMandRecords;

public class Main {
 public static void main(String[] args) {
    enum Days {
        Sunday, Monday, Tuesday, Wednesday, Thursday, Friday, Satarday,

       // void print(){
        //}
    };

    // Days days = Days.Sunday;


    User user = new User("Ram", 8);
    user.name();
    user.age();
     
 }   
}

record User(String name, int age){

}