package DSA.SlidingWindow.MinimumSizeSubarraySum;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<Integer>();

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int target = sc.nextInt();
        for(int i = 0; i < n; i++){
            list.add(sc.nextInt());
        }

        int minVal = Integer.MAX_VALUE;
        int sum = 0;
        int i = 0;
        for(int j = 0; j < n; j++){
            sum += list.get(j);

            while(sum >= target){
                if(i == j){// this condition is not nessesary 
                    System.out.println("Subarray min size :" + 1); 
                    break;
                }
                
                int currMIN = j - i + 1;
                
                minVal = Math.min(currMIN, minVal);
                sum -= list.remove(i);
                i++;

            }
        }

        if(minVal == Integer.MAX_VALUE){
            System.out.println("Ans is not found");
        }
        else{
            System.out.println("Min Length Subarray is :" + minVal);
        }
    }
}
