package multithreading.synchronization;

public class LockWithCustomObjects {
    private static final Object lock1 = new Object();
    private static final Object lock2 = new Object();

    private static int counter1 = 0;
    private static int counter2 = 0;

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
        System.out.println(counter1 + "------" + counter2);
    }

    private static void increment1() {
        synchronized (lock1) {
            counter1++;
        }
    }

    private static void increment2() {
        synchronized (lock2) {
            counter2++;
        }
    }
}


// Now, instead of both threads trying to lock at the class level,
// each one will have an explicit lock object which it can use to lock
// and execute the critical section