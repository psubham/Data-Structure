package org.example.problem;

import java.util.ArrayList;
import java.util.List;

public class permutationsum implements irunner{
    @Override
    public void runner() {
        int[] nums = {2, 3, 2, 6, 7};
        int target = 7;

        List<List<Integer>> result = subset(nums, target);
        System.out.println("Subsets with target sum " + target + ": " + result);
    }
    List<List<Integer>> subset(int num[], int target){
        List<List<Integer>> result = new ArrayList<>();
        backtracking(result, new ArrayList<>(), target, 0 , num);
        return result;
    }
    void backtracking(List<List<Integer>> result, List<Integer> path, int target, int index, int[] nums){
        if(target == 0){
            result.add(new ArrayList<>(path));
            return;
        }
        if (target < 0) return;

        for(int i = 0; i< nums.length;i++){
            path.add(nums[i]);
            backtracking(result, path,target-nums[i], i+1, nums);
            path.removeLast();
        }
    }
}
