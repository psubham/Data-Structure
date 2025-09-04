package org.example.problem;

import java.util.HashMap;
import java.util.Map;

public class subArrayEqualK implements irunner{

    // below one will wrk for posiitve number only
    public int subArrayResult(int[] nums, int k){
        int res = 0;
        int l = 0, r = 0, currSum = 0;
        while(r < nums.length){
            currSum += nums[r];
            while(currSum > k){
                currSum -= nums[l];
                l++;
            }
            while(currSum == k){
                res++;
                currSum -= nums[l];
                l++;
            }
            r++;
        }
        return res;
    }

    // prefix sum + hashmap
    public int subArrayResultWithNegative(int[] nums, int k){
        int count = 0, sum = 0;
        Map<Integer, Integer> mp = new HashMap<>();
        mp.put(0, 1); // Base case: prefix sum 0 has frequency 1

        for (int num : nums) {
            sum += num;


            mp.put(sum, mp.getOrDefault(sum, 0) + 1);
        }
        return count;
    }
    @Override
    public void runner() {
        // prefix = [-1, -2, -1, -2 , -1]
        int [] nums = {-1,-1, 1, -1, 1};
        int k = 0;
        System.out.println(subArrayResultWithNegative(nums, k));
    }
}
