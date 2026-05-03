package multithreading.synchronized_collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class SynchronizedCollectionDemo {
    public static void main(String[] args) throws InterruptedException {
        Random random = new Random();
        final Object lock = new Object();
        List<Integer> l = new ArrayList<>();
//        List<Integer> l = Collections.synchronizedList(new ArrayList<>());

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                synchronized (lock) {
                    l.add(random.nextInt(1000));
                }
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                synchronized (lock) {
                    l.add(random.nextInt(1000));
                }
            }
        });
        t1.start();
        t2.start();

        t1.join();
        t2.join();
        System.out.println("size: " + l.size());
    }
}

/*

    Disadvantages of Collections.synchronized() approach
        - Coarse grained locking
        - Limited functionality
        - No fail fast iterators
        - performance overheads
    to mitigate this use concurrent collections
 */