package org.example.problem;

public class minrotatedarray implements irunner{
    @Override
    public void runner() {

    }
    int min(int[] num ){
        int n = num.length;
        if(num[0] < num[n-1]) return num[0];
        int l = 0, r = n-1;
        while(l < r){
            int mid = (l + r)/2;
            if(num[l] > num[mid])
                l = mid;
            else
                r = mid -1;
        }
        return num[l];
    }
}
