package DSA.Recursion.CombinationSum;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    
}

class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        // Sorting enables early stopping when the current candidate exceeds the remaining target
        Arrays.sort(candidates); 
        backtrack(candidates, target, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int[] candidates, int remaining, int start, List<Integer> current, List<List<Integer>> result) {
        if (remaining == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = start; i < candidates.length; i++) {
            // Stop early since candidates are sorted
            if (candidates[i] > remaining) {
                break;
            }
            
            // Choose the current number
            current.add(candidates[i]);
            
            // Pass 'i' (not 'i + 1') because the same element can be reused
            backtrack(candidates, remaining - candidates[i], i, current, result);
            
            // Backtrack to explore the next candidate
            current.remove(current.size() - 1);
        }
    }
}

