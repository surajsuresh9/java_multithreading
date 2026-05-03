package multithreading.concurrent_collections;

import java.util.concurrent.CountDownLatch;

public class CountdownLatchDemo {
    public static void main(String[] args) {

    }
}

class Restaurant {

    public static void main(String[] args) throws InterruptedException {
        int numOfChefs = 3;
        CountDownLatch latch = new CountDownLatch(numOfChefs);
        new Thread(new Chef("Chef-A", "Pizza", latch)).start();
        new Thread(new Chef("Chef-B", "Pasta", latch)).start();
        new Thread(new Chef("Chef-C", "Salad", latch)).start();

        latch.await(); // threads are held here

        System.out.println("All dishes are prepared, Ready to serve!");
    }
}

class Chef implements Runnable {
    final String dish;
    final String name;
    final CountDownLatch latch;


    Chef(String name, String dish, CountDownLatch latch) {
        this.dish = dish;
        this.name = name;
        this.latch = latch;
    }

    @Override
    public void run() {
        try {
            System.out.println(name + " is preparing dish: " + dish);
            Thread.sleep(2000);
            System.out.println(name + " has finished preparing dish: " + dish);
            latch.countDown();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
/*

Countdown Latch
    - a mechanism that helps in coordinating multiple threads
    - when the latch is opened, further processing can take place
    - say we have initialized the latch to 4, that means 4 threads have to count down
      the latch for further processing to take place

 */