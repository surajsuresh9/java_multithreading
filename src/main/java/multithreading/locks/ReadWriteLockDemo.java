package multithreading.locks;

import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteLockDemo {
    public static void main(String[] args) {
        SharedResource resource = new SharedResource();
        for (int i = 0; i < 2; i++) {
            Thread readerThread = new Thread(() -> {
                for (int j = 0; j < 3; j++) {
                    resource.getValue();
                }
            }, "Reader thread");
            readerThread.start();


            Thread writerThread = new Thread(() -> {
                for (int j = 0; j < 5; j++) {
                    resource.increment();
                }
            }, "Writer thread");
            writerThread.start();
        }
    }
}

class SharedResource {
    private int counter = 0;
    private final ReadWriteLock lock = new ReentrantReadWriteLock();

    void increment() {
        lock.writeLock().lock();
        try {
            counter++;
            System.out.println(Thread.currentThread().getName() + " writes: " + counter);
        } finally {
            lock.writeLock().unlock();
        }
    }

    void getValue() {
        lock.readLock().lock();
        try {
            System.out.println(Thread.currentThread().getName() + " reads: " + counter);
        } finally {
            lock.readLock().unlock();

        }
    }
}
/*
        ReadWrite Lock
        - A ReadWrite lock is a synchronization mechanism which allows multiple threads to read a shared
          resource concurrently but only 1 thread to write at a time
        - read lock can be used by n threads, or write lock can be used by 1 thread

        Internal Queue Structure
        - there will be 2 types of threads in the wait queue
            - 1 to read the data
            - 1 to write the data
        - the reader threads are allowed to acquire the read lock,
          after all the reader threads are done with their operations, the writer
          threads waiting in the same queue is allowed to acquire the right lock

        What happens when there is a writer thread waiting in the queue but the reader threads keep on coming
        into the queue?

        - This depends on the implementation chosen for teh read write lock
          ReentrantReadWriteLock


 */
