package DSA.DP.HouseRobberproblem;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        
    }
}
class Solution {
    public int rob(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        int[] memo = new int[nums.length];
        Arrays.fill(memo, -1);
        return robFrom(nums, nums.length - 1, memo);
    }

    private int robFrom(int[] nums, int i, int[] memo) {
        if (i < 0) return 0;
        if (i == 0) return nums[0];
        if (memo[i] != -1) return memo[i];

        int skip = robFrom(nums, i - 1, memo);
        int take = nums[i] + robFrom(nums, i - 2, memo);
        memo[i] = Math.max(skip, take);
        return memo[i];
    }
}

