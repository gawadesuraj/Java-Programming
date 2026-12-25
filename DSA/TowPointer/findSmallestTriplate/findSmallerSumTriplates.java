package DSA.TowPointer.findSmallestTriplate;
import java.io.BufferedInputStream;
import java.util.ArrayList;
import java.util.Scanner;

public class findSmallerSumTriplates {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //read the size of an array

        int n = sc.nextInt();
        int target = sc.nextInt();

        //declare arraylist
        ArrayList<Integer> list = new ArrayList<>();

        for(int i = 0; i < n; i++){
            list.add(sc.nextInt());
        }

        list.sort(null);
        int count = 0;

        for(int i = 0; i < n - 2; i++){
            
            int left = i + 1;
            int right = n - 1;

            while (left < right) {
                int currentSum = list.get(i) + list.get(left) + list.get(right);
                
                if (currentSum < target) {
                    // Since the list is sorted, if (i, left, right) is valid,
                    // all elements between left and right will also form valid triplets with i and left.

                    System.out.println(i + " " + left + " " + right);
                    count += (right - left);
                    left++;
                } else {
                    right--;
                }
            }
        }

        System.out.println(count);

        
    }
}