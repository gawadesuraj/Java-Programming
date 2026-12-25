package chapter12.Collections.ArrayList;
import java.util.ArrayList;
import java.util.Comparator;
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

        list.remove(2); //remove index elements from the index 2 and shift all element front

        // ArrayList<Integer> list2 = new ArrayList<>();

        // list.addAll(list2)

        list.contains(12); // check in list there exist 12 return true / false

        list.get(10); //give elements at index 10

        list.indexOf(50); //return an index of first occurance

        list.sort(null);
        list.sort(Comparator.reverseOrder());

        list.clear();
    }
    
}
