package multithreading.locks;

import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockDemo {
    private final ReentrantLock lock = new ReentrantLock();
    private int sharedData = 0;

    void methodA() {
        lock.lock();
        try {
            sharedData++;
            System.out.println(Thread.currentThread().getName() + " Method A: sharedData: " + sharedData);
            // call methodB which also requires the lock
            methodB();
        } finally {
            lock.unlock();
        }
    }

    void methodB() {
        lock.lock();
        try {
            sharedData--;
            System.out.println(Thread.currentThread().getName() + " Method B: sharedData: " + sharedData);
        } finally {
            lock.unlock();
        }
    }

    public static void main(String[] args) {
        ReentrantLockDemo reentrantLockDemo = new ReentrantLockDemo();
        for (int i = 0; i < 5; i++) {
            new Thread(reentrantLockDemo::methodA).start();
        }
    }

}

/*
            ReentrantLock
                - Allows a thread to reacquire the same lock multiple times
                  without causing any deadlocks
                - A thread which holds the lock can acquire it again without blocking itself
                  if the lock is reentrant.
                - In contrast with a non-reentrant lock, when a thread
                  attempts to acquire the lock again without releasing it first, the thread could get blocked
                  and a deadlock situation can occur

           How does it work?
                - The locking mechanism keeps track of the lock being held by the thread
                - In the case of non-reentrant lock, attempting to acquire the lock again within the same thread
                  typically results in blocking the thread. In the case of reentrant lock, the lock mechanism allows the same
                  thread to acquire the lock multiple times without blocking itself, effectively the held count for the lock
                  by the given thread is incremented since the lock is already acquired.
                - There is no sense of reacquiring it, this is achieved by maintaining a count of how many times the lock
                  has been acquired by the same thread.
                - The lock is only released when the count reaches 0, it indicates that the thread has released the lock, the same
                  number of times it has acquired the lock

 */