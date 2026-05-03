package multithreading.sequential;

public class ThreadJoinExample {
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 4; i++) {
                System.out.println(Thread.currentThread().getName() + ": " + i);
            }
        }, "thread-1");
        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 24; i++) {
                System.out.println(Thread.currentThread().getName() + ": " + i);
            }
        }, "thread-2");

        System.out.println("Starting thread execution..");
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        // waits for threads t1 and t2 to finish
        System.out.println(Thread.currentThread().getName() + " with priority: " + Thread.currentThread().getPriority() + " exiting..."); // main-thread, highest priority
    }
}


