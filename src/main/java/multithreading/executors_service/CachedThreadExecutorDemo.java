package multithreading.executors_service;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CachedThreadExecutorDemo {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newCachedThreadPool();
        for (int i = 0; i < 10_000; i++) {
            executorService.execute(new Work(i));
        }
        executorService.shutdown();
    }
}

class TaskOne implements Runnable {
    final int taskId;

    TaskOne(int taskId) {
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

