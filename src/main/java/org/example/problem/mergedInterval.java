package org.example.problem;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class mergedInterval implements irunner{
    public int[][] mergedInterval(int[][] intervals){
        if(intervals.length == 0) return new int[0][2];
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        int[] curr = intervals[0];
        List<int[]> result = new ArrayList<>();
        for(int[] next : intervals){
            if(next[0] <= curr[1]){
                curr[1] = Math.max(curr[1], next[1]);
            }else{
                result.add(curr);
                curr = next;
            }
        }
        return  result.toArray(new int[result.size()][]);
    }
    @Override
    public void runner() {

    }
}
