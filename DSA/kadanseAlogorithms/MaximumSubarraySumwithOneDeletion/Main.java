package DSA.kadanseAlogorithms.MaximumSubarraySumwithOneDeletion;

public class Main {

    public static void main(String[] args) {
        
    }
}

class Solution {
    public int maximumSum(int[] arr) {
        int n = arr.length;
        
        // Maximum subarray sum ending at current index with 0 deletions
        int noDelete = arr[0];
        
        // Maximum subarray sum ending at current index with 1 deletion
        int oneDelete = 0; 
        
        int maxSum = arr[0];
        
        for (int i = 1; i < n; i++) {
            // Update oneDelete first so it uses the previous iteration's noDelete:
            // Either delete arr[i] (keep previous noDelete) OR extend previous oneDelete
            oneDelete = Math.max(noDelete, oneDelete + arr[i]);
            
            // Standard Kadane's update for 0 deletions
            noDelete = Math.max(arr[i], noDelete + arr[i]);
            
            // Track the overall maximum across both states
            maxSum = Math.max(maxSum, Math.max(noDelete, oneDelete));
        }
        
        return maxSum;
    }
}

