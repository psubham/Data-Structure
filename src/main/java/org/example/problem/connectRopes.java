package org.example.problem;

import java.util.PriorityQueue;

// classy greedy question with tricy after addition again add back.
public class connectRopes implements  irunner {
    @Override
    public void runner() {
        int[] ropes = {4, 3, 2, 6};
        System.out.println(minimumCost(ropes)); // Output: 29
    }
    PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
    private int minimumCost(int [] arry){
        for(int ele: arry)
            priorityQueue.offer(ele);
        int cost = 0;
       while(priorityQueue.size() >=1){
           int first = priorityQueue.poll();
           int second = priorityQueue.poll();
           int tot = (first+second);
           cost += tot;
           priorityQueue.offer(tot);  ///------> this is the tricky part as ones added will be large.
       }
       return cost;
    }
}
