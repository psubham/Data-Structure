package org.example.problem;

import java.util.TreeMap;

public class maxlenLessThanK implements irunner{
    /*
    if no contain -ve use prefix sum
    if no negative sliding window
     */
    @Override
    public void runner() {

    }
    int sum(int[] nums, int k){
        int res =0;
        int l = 0, r = 0, sum = 0;
        for(int i = 0 ; i< nums.length;i++){
            sum += nums[i];
            while(sum > k ){
                sum -=nums[l++];
            }
            ///  result after proper window
            res = Math.max(res, r-l);
        }
        return res;
    }
    int sumWithNegative(int[] nums, int k){
        int res =0;
        TreeMap<Integer, Integer> prefixSum = new TreeMap<>();
        int prefix = 0;
        for (int i= 0; i < nums.length;i++){
            prefix += nums[i];
            // 0,2, j, 33,...3343, i
            // pre[i] - pre[j] <= k
            // pre[j] >= pre[i] -k;
            // pre[i] <= pre[j] + k
            Integer floor = prefixSum.ceilingKey(nums[i]-k);
            if(floor != null){
                int l = prefixSum.get(floor);
                res = Math.max(res, i-l);
            }
            prefixSum.putIfAbsent(prefix, i);
        }
        return res;
    }
}
