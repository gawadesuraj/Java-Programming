package DSA.DP.climbstairs;

import java.util.HashMap;

public class Main {
    
    static HashMap<Integer, Integer> dp = new HashMap<>();
    public static void main(String[] args) {
        int n = 3;

        System.out.println(climbstairs(n));
    }

    public static int climbstairs(int n){
        if (n == 0) {
            return 1;
        }
        if(n < 0){
            return 0;
        }

        if(dp.containsKey(n)){
            return dp.get(n);
        }

        int val = climbstairs(n - 1) + climbstairs(n - 2);
        dp.put(n, val);
        return val;
    }


}
