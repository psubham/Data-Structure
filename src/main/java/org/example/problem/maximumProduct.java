package org.example.problem;

public class maximumProduct implements irunner{
    @Override
    public void runner() {

    }
    int maxproduct(int[] arr){
        int max = 1, min =  1;
        int res =1;
        for(int i = 0; i<arr.length;i++){
            int tmp = max;
            max = Math.max(arr[i], Math.max(arr[i]*max, arr[i]*min));
            min = Math.min(arr[i], Math.min(arr[i]*tmp, arr[i]*min));
            res = Math.max(res, max);
        }
        return res;
    }
}
