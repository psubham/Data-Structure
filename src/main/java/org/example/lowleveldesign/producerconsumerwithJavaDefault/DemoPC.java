package org.example.lowleveldesign.producerconsumerwithJavaDefault;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class DemoPC {
    public void start() throws InterruptedException {
        BlockingQueue<Integer> q = new ArrayBlockingQueue<>(3);
        int N = 10;

        Thread p = new Thread(new Producer(q, 1, N), "producer");
        Thread c = new Thread(new Consumer(q, N), "consumer");

        c.start(); p.start();
        p.join(); c.join();
        System.out.println("done");
    }
}
