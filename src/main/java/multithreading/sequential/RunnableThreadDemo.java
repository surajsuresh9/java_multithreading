package multithreading.sequential;

public class RunnableThreadDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(new ThreadOne(), "thread-1");
        Thread t2 = new Thread(new ThreadOne(), "thread-2");
        Thread t3 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println(Thread.currentThread().getName() + ": " + i);
            }
        }, "thread-3");
        t1.start();
        t2.start();
        t3.start();
        t1.join();
        t2.join();
        t3.join();
        // no sequence
        // thread scheduler schedules which thread will run next
    }
}

class ThreadOne implements Runnable {
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(Thread.currentThread().getName() + ": " + i);
        }
    }
}

class ThreadTwo implements Runnable {
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(Thread.currentThread().getName() + ": " + i);
        }
    }
}


