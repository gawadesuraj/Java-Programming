package DSA.SlidingWindow.findMaxSubArrayofSIzeK;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<Integer>();

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();

        for(int i = 0; i < n; i++){
            list.add(sc.nextInt());
        }
        int maxSum = 0;
        for(int  i = 0; i < k; i++){
            maxSum += list.get(i);
        }

        for(int i = 0, j = k; j < n; i++, j++){
            int sum = maxSum - list.get(i) + list.get(j);

            maxSum = Math.max(sum, maxSum);
        }

        System.out.println(maxSum);
    }
}
