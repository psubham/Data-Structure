package org.example.problem;

import java.util.*;

public class groupAnagram implements irunner{
    @Override
    public void runner() {
        String[] str = {"eat","tea","tan","ate","nat","bat"};
        System.out.println(groupAllAnagram(str));
    }
    List<List<String>> groupAllAnagram(String[] strs){
     Map<String, List<String>> group = new HashMap<>();
     for(String str: strs){
         String hash = gethash(str);
         group.computeIfAbsent(hash, x-> new ArrayList<>() );
         group.get(hash).add(str);
     }
     return group.values().stream().toList();
    }
    String gethash(String str){
        Map<Character, Integer> count = new TreeMap<>(); // order needed
        for(int i=0; i< str.length();i++){
            count.put(str.charAt(i), count.getOrDefault(str.charAt(i),0 )+1);
        }
        return count.toString();
    }
}
