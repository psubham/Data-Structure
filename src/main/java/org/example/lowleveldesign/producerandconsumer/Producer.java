package org.example.lowleveldesign.producerandconsumer;

public class Producer implements Runnable{
    private final BoundedBlockingQueue<Integer> q; private final int start, count;

    public Producer(BoundedBlockingQueue<Integer> q, int start, int count) { this.q=q; this.start=start; this.count=count; }
    @Override
    public void run() {
        for (int i=0;i<count;i++) {
            try { q.put(start + i); } catch (InterruptedException ignored) { Thread.currentThread().interrupt(); }
        }
    }
}
