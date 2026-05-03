package multithreading.locks;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class LockDemo {
    public static void main(String[] args) {
        ConditionDemo conditionDemo = new ConditionDemo();
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                conditionDemo.produce(i);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                conditionDemo.consume();
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        t1.start();
        t2.start();
    }
}

class ConditionDemo {
    private final Integer MAX_SIZE = 5;
    private final Lock lock = new ReentrantLock();
    private final Queue<Integer> buffer = new LinkedList<>();
    private final Condition bufferNotFull = lock.newCondition();
    private final Condition bufferNotEmpty = lock.newCondition();

    void produce(int i) {
        lock.lock();
        try {
            // processing
            while (buffer.size() == MAX_SIZE) {
                bufferNotFull.await();
            }
            buffer.offer(i);
            System.out.println("Produced >> " + i);
            bufferNotEmpty.signal();
            Thread.sleep(500);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            lock.unlock();
        }
    }

    void consume() {
        lock.lock();
        try {
            // processing
            while (buffer.isEmpty()) {
                bufferNotEmpty.await();
            }
            System.out.println("Consumed << " + buffer.poll());
            bufferNotFull.signal();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            lock.unlock();
        }
    }

}

/*
        Locks
        - provide a mechanism to control access to shared resources
          ensuring only 1 thread can access the resource and a given point of time
        - helps in preventing data corruption and other concurrency issues

        Synchronized blocks vs locks

        Synchronized blocks
        - Synchronized blocks use 'synchronized' keyword to ensure that only 1
          thread can access a particular section of code at a given point of time
        - They provide intrinsic locking which means the lock associated with the object
          is acquired and released automatically by the JVM
        - easier to use and require less boilerplate code compared to locks however they
          have limitations such as lack of flexibility and lock acquisition and the inability to handle
          interrupts

        Locks
        - locks provide more flexibility and control over locking mechanisms
        - Java lock interface and its implementations allow to manually acquire and release the locks
        - You can acquire and release the locks blocks in any sequence and in any scope
          which isn't possible with synchronized
        - use synchronized for simple situations whereas use locks for synchronization scenarios where
          fine grain control and flexibility are required

        Both are important in managing access to a shared resource, and must be selected based upon the
        complexity and requirements

 */
