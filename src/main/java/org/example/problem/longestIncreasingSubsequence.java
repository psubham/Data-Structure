package org.example.problem;

public class longestIncreasingSubsequence implements irunner{
    public int lengthOfLIS(int[] nums) {
        if (nums == null || nums.length == 0) return 0;
        int max = 1;
        int dp[] = new int [nums.length];
        for(int i = 0 ; i < nums.length;i++)
            dp[i] = 1;
        for(int i = nums.length -2 ; i >= 0 ; i--){
            for(int j = i+1 ; j <= nums.length-1;j++){
                if(nums[i] < nums[j])
                    dp[i] = Math.max(dp[i], 1 + dp[j]);
            }
            max = Math.max(max, dp[i]);
        }
        return max;
    }

    @Override
    public void runner() {
        int[] nums = {10,9,2,5,3,7,101,18};
        lengthOfLIS(nums);
    }
}
