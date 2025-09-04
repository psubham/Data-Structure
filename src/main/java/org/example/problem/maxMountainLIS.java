package org.example.problem;

import java.util.Arrays;

public class maxMountainLIS implements irunner{
    @Override
    public void runner() {
        maxMountainLIS mis = new maxMountainLIS();
        int[] num = {2,1,1,5,6,2,3,1};
        System.out.println(mis.minimumMountainRemovals(num));
    }
    private int minimumMountainRemovals(int[] nums) {
        int lis[] = new int[nums.length];
        int lds[] = new int[nums.length];
        for(int i = 0 ; i < nums.length;i++){
            int val = 1;

            for(int  j = 0 ; j< i ; j++){
                if(nums[j] < nums[i])
                    val = Math.max(val, lis[j]+1);
            }
            lis[i] = val;

        }
        System.out.println(Arrays.toString(lis));

        for(int i =  nums.length -1; i >=0 ; i--){
            int val = 1;

            for(int  j = i+1 ; j< nums.length ; j++){
                if(nums[j] < nums[i])
                    val = Math.max(val, lds[j]+1);
            }
            lds[i] = val;

        }
        System.out.println(Arrays.toString(lds));
        int max = 0;
        for(int i = 0 ; i < nums.length;i++)
            if( lis[i] > 1 &&  lds[i] > 1)
                max = Math.max(max,lis[i] + lds[i] -1);
        return nums.length - max;
    }

}
