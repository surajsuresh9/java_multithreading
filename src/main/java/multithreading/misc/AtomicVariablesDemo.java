package multithreading.misc;

import java.util.concurrent.atomic.AtomicInteger;

public class AtomicVariablesDemo {
    //    private static int count = 0; // leads to inconsistent results, not 20_000
    private static AtomicInteger count = new AtomicInteger(0);

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 10_000; i++) {
                count.incrementAndGet();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 10_000; i++) {
                count.incrementAndGet();
            }
        });
        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("count:" + count);
    }
}

/*
        Atomic Variables
         - read -> modify -> write cycle
         -  count++ operation sis divided into 3 steps:
            - load count value
            - operate on the value
            - set the value back to count

         - Types of atomic variables
            - AtomicInteger
            - AtomicBoolean
            - AtomicLong

         - Basic operations
            - get()
            - set()
            - compareAndSet(expected, update)
            - getAndIncrement()/ incrementAndGet()
            - getAndDecrement()/ decrementAndGet()

 */