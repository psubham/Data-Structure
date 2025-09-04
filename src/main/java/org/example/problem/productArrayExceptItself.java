package org.example.problem;

import java.util.Arrays;

public class productArrayExceptItself implements irunner{
    public Integer[] productExceptItself(Integer[] nums){
        Integer[] lres = new Integer[nums.length];
        lres[0] = 1;
        for(int i = 1 ; i< nums.length;i++){
            lres[i] = lres[i-1]*nums[i-1];
        }
        Integer prev =1;
        for(int i = nums.length -1 ; i >= 0 ;i--){
            lres[i] *=  prev;
            prev *= nums[i];
        }
        return lres;
    }
    @Override
    public void runner() {
        Integer[] num1  = {1,4,10,1,2};
        Integer[] res  = productExceptItself(num1);
        System.out.println(Arrays.toString(Arrays.stream(res).toArray()));
    }
}
