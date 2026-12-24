package chapter12.Collections.ArrayList;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        ArrayList <Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(40);
        list.add(300);
        list.add(100);
        list.add(140);
        list.add(120);
        list.add(180);

        list.add(2, 500);//shift all elements to next

        list.size();
        
        list.set(2, 555); //replace index two element by 555
    }
    
}
