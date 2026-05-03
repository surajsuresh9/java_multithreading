package multithreading.synchronization;

import java.util.LinkedList;
import java.util.List;

public class ProducerConsumer {
    public static void main(String[] args) {
        Worker worker = new Worker(5, 0);
        Thread t1 = new Thread(() -> {
            try {
                worker.produce();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        Thread t2 = new Thread(() -> {
            try {
                worker.consume();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        t1.start();
        t2.start();
    }

    static class Worker {
        private int sequence = 0;
        private int top = 5;
        private int bottom = 0;
        private final List<Integer> container;
        private final Object LOCK = new Object();

        Worker(int top, int bottom) {
            this.top = top;
            this.bottom = bottom;
            container = new LinkedList<>();
        }

        void produce() throws InterruptedException {
            while (true) {
                synchronized (LOCK) {
                    while (container.size() == top) {
                        System.out.println("container size full.. waiting for space");
                        LOCK.wait();
                    }
                    int next = sequence++;
                    System.out.println("Produced: " + next);
                    container.add(next);
                    LOCK.notify();
                }
                Thread.sleep(500);
            }
        }

        void consume() throws InterruptedException {
            while (true) {
                synchronized (LOCK) {
                    while (container.size() == bottom) {
                        LOCK.wait();
                    }
                    System.out.println("Consumed: " + container.remove(0));
                    LOCK.notify();
                }
                Thread.sleep(2500);
            }
        }
    }
}
