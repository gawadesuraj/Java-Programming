package DSA.Recursion.SumOfanArray;


public class SubarraySumRecursion {
    public static void printSubarraySums(int[] arr, int start, int end, int currentSum) {
        // Base case: All starting points have been processed
        if (start == arr.length) {
            return;
        }

        // If 'end' reaches the end of the array, move 'start' forward and reset
        if (end == arr.length) {
            printSubarraySums(arr, start + 1, start + 1, 0);
            return;
        }

        // Add the current element to the running subarray sum
        currentSum += arr[end];
        System.out.println("Subarray [" + start + ".." + end + "] Sum = " + currentSum);

        // Expand the current subarray by moving 'end' forward
        printSubarraySums(arr, start, end + 1, currentSum);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        printSubarraySums(arr, 0, 0, 0);
    }
}
