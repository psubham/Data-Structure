package org.example.lowleveldesign.producerconsumerwithJavaDefault;


import java.util.concurrent.BlockingQueue;

public class Producer implements Runnable {
    private final BlockingQueue<Integer> q;
    private final int start, count;
    public Producer(BlockingQueue<Integer> q, int start, int count){ this.q=q; this.start=start; this.count=count; }

    @Override public void run() {
        try {
            for (int i=0;i<count;i++) q.put(start + i); // blocks if full
        } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}

