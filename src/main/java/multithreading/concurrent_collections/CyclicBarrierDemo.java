package multithreading.concurrent_collections;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

public class CyclicBarrierDemo {
}

class MultiStageTour {
    static final int NUM_TOURISTS = 5;
    static final int STAGES = 3;
    static final private CyclicBarrier cyclicBarrier = new CyclicBarrier(NUM_TOURISTS, () -> {
        System.out.println("Tour guide starts speaking...");
    });

    public static void main(String[] args) {
        for (int i = 0; i < NUM_TOURISTS; i++) {
            new Thread(new Tourist(i)).start();
        }
    }

    static class Tourist implements Runnable {
        final int touristId;

        Tourist(int touristId) {
            this.touristId = touristId;
        }

        @Override
        public void run() {
            for (int i = 0; i < STAGES; i++) {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("Tourist: " + touristId + " arrives at Stage " + (i + 1));
                try {
                    cyclicBarrier.await();
                } catch (InterruptedException | BrokenBarrierException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
}

/*
    Cyclic Barrier (checkpoint)
        - A mechanism that allows threads to wait for other threads at a checkpoint,
          before proceeding further, once all the threads are at the checkpoint, the barrier
          is stripped and the code execution continues
 */