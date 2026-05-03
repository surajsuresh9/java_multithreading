package multithreading.synchronization;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class SemaphoreDemo {
}

class Scrapper {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService service = Executors.newCachedThreadPool();
        for (int i = 0; i < 15; i++) {
            service.execute(ScrapperService.INSTANCE::scrape);
        }
        service.shutdown();
    }
}

enum ScrapperService {
    INSTANCE;
    private Semaphore semaphore = new Semaphore(3);

    void scrape() {
        try {
            semaphore.acquire();
            invokeScrapeBot();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            semaphore.release();
        }
    }

    private void invokeScrapeBot() {
        try {
            System.out.println("Scrapping data...");
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
/*

        Semaphore
            (A semaphore is a system of visual signaling using two flags held in specific positions to represent letters or numbers)
        - Semaphore is a synchronization mechanism to control access to a shared resource in
          a multithreaded program
        - It uses counters to manage the number of allowed access to a shared resource preventing
          race conditions and ensuring safe concurrent operations

        Methods of semaphore
            - tryAcquire()
            - tryAcquire(timeout)
            - availablePermits()
            - new Semaphore(count, fairness)
 */