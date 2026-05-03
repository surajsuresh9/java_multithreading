package multithreading.synchronization;

public class WaitNotifyDemo {
    private static final Object LOCK = new Object();

    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            try {
                one();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        Thread t2 = new Thread(() -> {
            try {
                two();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        t1.start();
        t2.start();
    }

    static void one() throws InterruptedException {
        synchronized (LOCK) {
            System.out.println("Hello from one()");
            LOCK.wait();
            System.out.println("back again in one()");
            LOCK.notify();
        }
    }

    static void two() throws InterruptedException {
        synchronized (LOCK) {
            System.out.println("Hello from two()");
            LOCK.notify();
            LOCK.wait();
            System.out.println("Hello from two() after waiting");
        }
    }
}
