package DSA.TowPointer.arrangeTriplenumSqeuence;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
     
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        ArrayList<Integer> list = new ArrayList<Integer>(); 

        for(int i = 0; i < n; i++){
            list.add(sc.nextInt());
        }

        int left = 0;
        int right = n - 1;
        int moveptr = 0;

        while(moveptr <= right){
            if(list.get(moveptr) < 1){
                Collections.swap(list, left, moveptr);
                moveptr++;
                left++;
                
            }
            else if(list.get(moveptr) > 1 ){
                Collections.swap(list, right, moveptr);
                right--;
                moveptr++;
            }
            else{
                moveptr++;
            }
        }
        System.out.println(list);
    }

    
}
