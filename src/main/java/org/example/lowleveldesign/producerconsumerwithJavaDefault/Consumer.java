package org.example.lowleveldesign.producerconsumerwithJavaDefault;

import java.util.concurrent.BlockingQueue;

public class Consumer implements Runnable {
    private final BlockingQueue<Integer> q;
    private final int totalToConsume;
    public Consumer(BlockingQueue<Integer> q, int totalToConsume){ this.q=q; this.totalToConsume=totalToConsume; }

    @Override public void run() {
        try {
            for (int i=0;i<totalToConsume;i++) {
                int x = q.take();                   // blocks if empty
                System.out.println("consumed " + x);
            }
        } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}