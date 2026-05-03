package multithreading.sequential;

public class ThreadPriorityExample {
    public static void main(String[] args) {
//        System.out.println("name: " + Thread.currentThread().getName() + ", priority: " + Thread.currentThread().getPriority());
//        Thread.currentThread().setPriority(Thread.MAX_PRIORITY);
//        System.out.println("name: " + Thread.currentThread().getName() + ", priority: " + Thread.currentThread().getPriority());
        System.out.println("Hi from Main");
        Thread t1 = new Thread(() -> {
            System.out.println("user thread");
        });
        t1.setPriority(Thread.MAX_PRIORITY);
        t1.start();
    }
}
