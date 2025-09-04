package org.example.problem;

import java.util.HashSet;

public class LongestStringWithoutRepeating implements irunner{
    public String longestUniqueString(String str){
        HashSet set = new HashSet();
        int r =0 , l = 0;
        int resl = 0, resr =0;
        int max = 0;
        while(r < str.length()){
            while(set.contains(str.charAt(r))){
                set.remove(str.charAt(l));
                l++;
            }
            set.add(str.charAt(r));
            if(max < r-l){
                resl = l;
                resr = r;
                max = r-1;
            }
            r++;
        }
        return str.substring(resl, resr+1);
    }

    @Override
    public void runner() {
        String str = "abcabcdbb";
        String res = longestUniqueString((str));
        System.out.println(res);
    }
}
