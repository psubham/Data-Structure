package org.example.lowleveldesign.producerandconsumer;

public class Consumer implements Runnable{
    private final BoundedBlockingQueue<Integer> q;
    Consumer(BoundedBlockingQueue<Integer> q) { this.q=q; }
    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            try { System.out.println("Consumed: " + q.take()); }
            catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }
    }
}
