package org.example.problem;

import java.util.HashMap;

public class minimumWindowSubstring implements irunner{
    /*
    Input: s = "ADOBECODEBANC", t = "ABC"
    Output: "BANC"
     */
    public String minimumSubstring(String t, String s ){
        HashMap<Character, Integer> sfreq = new HashMap<>();
        HashMap<Character, Integer> tfreq = new HashMap<>();
        int sHave = 0, tHave =0;
        for(int i = 0; i < s.length();i++){
            if(!sfreq.containsKey(s.charAt(i)))
                sHave +=1;
            sfreq.put(s.charAt(i), sfreq.getOrDefault(s.charAt(i), 0)+1);
        }
        int r =0 , l = 0, min = Integer.MAX_VALUE;
        int lstr = 0, rstr = 0;
        while( r < t.length()){
            Character ch = t.charAt(r);
            tfreq.put(ch, tfreq.getOrDefault(ch, 0)+1);
            if(tfreq.get(ch) == sfreq.getOrDefault(ch, 0))
                tHave +=1;
            while(tHave == sHave){
                if((r-l) < min){
                    lstr = l;
                    rstr = r;
                }
                int tlastFreq = tfreq.get(t.charAt(l))-1;
                tfreq.put(t.charAt(l), tlastFreq);
                if(tlastFreq < sfreq.getOrDefault(t.charAt(l), 0))
                    tHave -=1;
                l++;
            }
            r++;
        }
        return  t.substring(lstr, rstr+1);
    }


    @Override
    public void runner() {
       String s = "ADOBECODEBANC", t = "ABC";
       String res = minimumSubstring(s,t);
       System.out.println(res);
    }
}
