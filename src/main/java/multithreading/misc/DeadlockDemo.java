package multithreading.misc;

import java.lang.management.ManagementFactory;
import java.lang.management.ThreadInfo;
import java.lang.management.ThreadMXBean;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class DeadlockDemo {
    private static final Lock lockA = new ReentrantLock();
    private static final Lock lockB = new ReentrantLock();

    static void workerOne() {
        lockA.lock();
        System.out.println("workerOne() acquired lockA");
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        lockB.lock();
        System.out.println("workerOne() acquired lockB");
        lockA.unlock();
        lockB.unlock();
    }

    static void workerTwo() {
        lockB.lock();
        System.out.println("workerTwo() acquired lockB");
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        lockA.lock();
        System.out.println("workerTwo() acquired lockA");
        lockA.unlock();
        lockB.unlock();
    }

    public static void main(String[] args) {
        DeadlockDemo demo = new DeadlockDemo();
        new Thread(DeadlockDemo::workerOne).start();
        new Thread(DeadlockDemo::workerTwo).start();
        new Thread(() -> {
            ThreadMXBean threadMXBean = ManagementFactory.getThreadMXBean();
            while (true) {
                long[] threadIds = threadMXBean.findDeadlockedThreads();
                if (threadIds != null) {
                    System.out.println("Deadlock detected");
                    for (long id : threadIds) {
                        System.out.println("Thread with id: " + id + " is in deadlock");
                    }
                    break;
                }
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }).start();
    }
}
