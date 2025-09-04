package org.example.problem;

public class maximumsubarr implements irunner{
    @Override
    public void runner() {
        int[] arr= {-2,1,-3,4,-1,2,1,-5,4};
        System.out.println(sum(arr));

    }

    /**
     * its kadane algorithm
     * @param nums
     * @return
     */
    private int sum(int[] nums) {
        int maxSoFar = nums[0];
        int currentSum = nums[0];

        for (int i = 1; i < nums.length; i++) {
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSoFar = Math.max(maxSoFar, currentSum);
        }

        return maxSoFar;
    }
}
