package org.example.problem;

import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

public class kLargest implements irunner{
     int klargestElement(int[] nums, int k){
        PriorityQueue<Integer> pq = new PriorityQueue<>(k);
        for(int num: nums){
            pq.offer(num);
            if(pq.size() > k) pq.poll();
        }


        return pq.poll();
    }
    static void step(){}
    int kSmallestElement(int[] nums, int k){
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int num: nums){
            pq.offer(num);
            if(pq.size() > k) pq.poll();
        }
        return pq.poll();
    }
    @Override
    public void runner() {
        int[] nums = {1,4,2,5,7,3};
        kLargest k = new kLargest();
        System.out.println(kSmallestElement(nums,3));
        Runnable task = () -> {
            int result = k.klargestElement(nums, 3);
            System.out.println("3rd Largest: " + result);
        };

    }
}
