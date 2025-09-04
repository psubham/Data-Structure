package org.example.inteview.walmart;

import org.example.problem.irunner;

import java.security.Identity;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public  class Solution implements irunner {
    /*
    P Subham Patro

    stack or queue. 2nd non repeating character from giving string
    ignore space & captal & small letter.


     */

    @Override
    public void runner() {
//        String input = "P subhampatro";
//        System.out.println("Seconf non reperating: " +  secondNonReperating(input, 2));
        List<Integer> input = new ArrayList<>();
        input.add(2);
        input.add(44);
        input.add(12);
        input.add(54);
        input.add(104);
        input.add(11);

        input.add(101);
        System.out.println("Max integer ");
        createTreeMapEven(input);
    }

/**
 * trre map - one even
 * tree map - all
 *
 */

    private void createTreeMapEven(List<Integer> list){
        TreeMap<Integer, Integer> map = new TreeMap<>();
        map.putAll(list.stream()
                .filter(a -> a%2 == 0)
                .collect(Collectors.toMap(Function.identity(), Function.identity())));

        System.out.println(map.toString());

        TreeMap<Integer, Integer> allmap = new TreeMap<>();
        allmap.putAll(list.stream()
                .collect(Collectors.toMap(Function.identity(), Function.identity())));
        System.out.println(allmap.toString());

    }
//    private  Character secondNonReperating(String str, int k){
//        HashMap<Character, Integer> freMap = new HashMap<>();
//        Deque<Character> queue = new ArrayDeque<>();
//        for(int i = 0 ; i<  str.length();i++){
//            char ch = Character.toLowerCase(str.charAt(i));
//            if(Character.isAlphabetic(ch)){
//                freMap.put(ch, freMap.getOrDefault(ch,0)+1);
//                queue.offer(ch);
//            }
//        }
//        int ocurence = 0;
//        Character res = null;
//        while(!queue.isEmpty()){
//            char ch = queue.poll();
//            if(freMap.get(ch) == 1)
//            {
//                ocurence++;
//            }
//            if(ocurence == k){
//                res = ch;
//                break;
//            }
//        }
//        return res;
//    }
}
