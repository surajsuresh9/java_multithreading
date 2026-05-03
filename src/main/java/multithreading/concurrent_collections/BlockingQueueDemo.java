package multithreading.concurrent_collections;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class BlockingQueueDemo {
    static final int CAPACITY = 10;
    static final BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(CAPACITY);

    public static void main(String[] args) throws InterruptedException {
        // producer thread
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 20; i++) {
                try {
                    queue.put(i);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println("Task produced");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        // consumer thread -1
        Thread t2 = new Thread(() -> {
            while (true)
                try {
                    Integer task = queue.take();
                    processTask(task, "ConsumerOne");
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
        });

        // consumer thread-2
        Thread t3 = new Thread(() -> {
            while (true)
                try {
                    Integer task = queue.take();
                    processTask(task, "ConsumerTwo");
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
        });
        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3  .join();


    }

    private static void processTask(Integer task, String consumerName) throws InterruptedException {
        System.out.println("Task being processed by " + consumerName + " : " + task);
        Thread.sleep(1000);
        System.out.println("Task consumed by " + consumerName);
    }


}

/*

    Blocking Queue
    - a DS which allows to safely put items onto the queue nad take items
      off the queue done ina  concurrent manner

    Interfaces
    - BlockingQueue
        - BlockingDeque (doubled ended queue that blocks threads when its capacity is reached)
        - TransferQueue (a queue which blocks until a consumes directly receives an item)

    main feature
    - if a thread tries to take an item from an empty queue it will be blocked
      until an item becomes available
    - if a thread tries to put an item into a full queue, iot will be blocked
      until there;s space to add the item
    - the queue uses a FIFO principle

    Major implementations
    - ArrayBlockingQueue
    - LinkedBlockingQueue
    - PriorityBlockingQueue
    - DelayQueue
    - SynchronousQueue

    Queue Operations
    - put(E e)
    - take()
    - offer(E e)
    - poll()
    - peek()

 */
