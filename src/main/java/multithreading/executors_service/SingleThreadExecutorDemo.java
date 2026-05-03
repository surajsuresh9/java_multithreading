package multithreading.executors_service;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/*
    4 types of Executor Service
       - SingleThreadExecutor
        - FixedThreadPoolExecutor
        - CachedThreadPool
        - ScheduledExecutor


 */
public class SingleThreadExecutorDemo {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newSingleThreadExecutor();
        for (int i = 0; i < 5; i++) {
            executorService.execute(new Task(i));
        }
        executorService.shutdown();
    }
}

class Task implements Runnable {
    final int taskId;

    Task(int taskId) {
        this.taskId = taskId;
    }

    @Override
    public void run() {
        System.out.println("Task: " + taskId + " being executed by thread: " + Thread.currentThread().getName());
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

