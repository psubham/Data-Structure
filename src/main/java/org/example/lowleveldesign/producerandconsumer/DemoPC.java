package org.example.lowleveldesign.producerandconsumer;

public class DemoPC {
    public void start() throws InterruptedException {
        BoundedBlockingQueue<Integer> q = new BoundedBlockingQueue<>(5);
        Thread c1 = new Thread(new Consumer(q));
        c1.start();
        Thread p1 = new Thread(new Producer(q, 0, 10));
        Thread p2 = new Thread(new Producer(q, 100, 10));
        p1.start(); p2.start();
        p1.join(); p2.join();
        c1.interrupt();}
}
