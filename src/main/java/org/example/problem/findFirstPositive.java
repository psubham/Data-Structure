package org.example.problem;

public class findFirstPositive implements irunner{

    /*
    [3,4,-1,1]
    2

     */
    public int firstMisingPositive(Integer[] nums){
        boolean containOne = false;
        int n = nums.length;
        for(int i = 0 ; i < n ; i++){
            if(nums[i] == 1)
                containOne = true;
            else if( nums[i] < 1 || nums[i] > n )
                nums[i] = 1;
        }
        if(!containOne) return 1;

        for(int i = 0 ; i < n ; i++){
            int index = Math.abs(nums[i]);

            if(nums[index-1] > 0) nums[index-1] *=-1;
        }
        for(int i = 0 ; i < n ; i++){
            if(nums[i] > 0) return i+1;
        }
        return n+1;
    }
    @Override
    public void runner() {
        Integer[] num  = {3,4,-1,1};
        Integer[] num1  = {3,4,0,1,2};
        int res  = firstMisingPositive(num1);
        System.out.println(res);
    }
}
