package chapter09.AccessModifire;

public class AccessModifier {
    public static void main(String[] args) {
        Main m = new Main("");
        m.rollNo = 100;
        // m.name = "Akash"; it is not access by outer class or other classes where it created only where it accessed
        Main m1 = new Main("Akash"); 
    }
}

class Main{
    private String name;
    int rollNo;
    Main(String name){
        this.name = name;
    }

    void display(){
        System.out.println("name :" + this.name);

    }
}
