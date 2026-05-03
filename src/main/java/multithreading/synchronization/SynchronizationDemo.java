package multithreading.synchronization;

import lombok.Getter;

public class SynchronizationDemo {
    private static int counter1 = 0;
    private static int counter2 = 0;

    public static void getCounter() {
        System.out.println(counter1 + " ----- " + counter2);
    }

    static synchronized void increment1() {
        counter1++; // critical section
    }

    static synchronized void increment2() {
        counter2++; // critical section
    }

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 10_000; i++) {
                increment1();
            }
        });
        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 10_000; i++) {
                increment2();
            }
        });
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        getCounter();
    }

    // Race conditions (happens on shared resource)
    // 1. Load counter value to memory
    // 2. increment counter value in memory
    // 3. set counter value back to variable

    // Problems with synchronization:

    // Monitor locks (aka intrinsic lock)
    //      Every object in Java is associated with a monitor which is a mutual exclusion mechanism used for synchronization
    //      So when a thread enters a synchronized block, it attempts to acquire thr monitor lock associated with the object
    //      on which synchronization is applied

    // If the lock is acquired by a thread, no other thread can get it until it is released by teh thread holding the lock
    // so the synchronized/ critical section allows only one thread to operate, the other are blocked/ waiting for the lock

    // Every object in Java has this intrinsic lock and the synchronized keyword acquires and releases this lock implicitly
    // when used at the method level or in the synchronized block

    // If synchronized is used at method level, it is coarse grained, the entire method will be blocked, even though the critical
    // section can be only a few lines long, this leads to reduced concurrency and bottlenecks

    // Also, synchronized when used at method level, we lose the fine grain control in more complex scenarios
    // Any subclass overriding a synchronized method should also maintain the synchronization behavior, and failure to do so
    // will lead to inconsistencies

    // when there are 2 methods which are synchronized at method level, each thread will have to wait for the other
    // thread to finish executing the synchronized method as the lock is held on the entire class

    // To overcome all these, it's advised to use explicit locking provided in java.util.concurrent pkg
    // such as Lock interfaces, Reentrant ock, ReadWriteLock etc
}
