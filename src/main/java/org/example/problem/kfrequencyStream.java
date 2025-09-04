package org.example.problem;

import java.util.*;

public class kfrequencyStream implements irunner{
    @Override
    public void runner() {
        kfrequencyStream fs = new kfrequencyStream();
        for (char c : "abacad".toCharArray()) fs.insert(c);

        System.out.println("Most frequent: " + fs.getKthMostFrequent(1)); // a
        System.out.println("2nd most frequent: " + fs.getKthMostFrequent(2)); // b or c
    }
    private Map<Character, Integer> freqMap = new HashMap<>();
    private TreeMap<Integer, Set<Character>> freqToChars = new TreeMap<>(Collections.reverseOrder());

    private void insert(char ch){
        int oldFreq = freqMap.getOrDefault(ch, 0);
        int newFreq = oldFreq + 1;

        freqMap.put(ch, newFreq);

        // Remove from old frequency bucket
        if (oldFreq > 0) {
            Set<Character> oldSet = freqToChars.get(oldFreq);
            oldSet.remove(ch);
            if (oldSet.isEmpty()) freqToChars.remove(oldFreq);
        }

        // Add to new frequency bucket
        freqToChars.computeIfAbsent(newFreq, x -> new HashSet<>()).add(ch);
    }
    private Character getKthMostFrequent(int k){
        int count = 0;
        for (Map.Entry<Integer, Set<Character>> entry : freqToChars.entrySet()) {
            for (char ch : entry.getValue()) {
                count++;
                if (count == k) return ch;
            }
        }
        return null;
    }
}
