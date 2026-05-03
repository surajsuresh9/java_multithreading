package multithreading.concurrent_collections;

import java.util.concurrent.Exchanger;

public class ExchangerDemo {
    static Exchanger exchanger = new Exchanger();

    public static void main(String[] args) {

        Thread t1 = new Thread(new FirstThread(exchanger));
        Thread t2 = new Thread(new SecondThread(exchanger));
        t1.start();
        t2 .start();
    }
}

class FirstThread implements Runnable {
    private final Exchanger<Integer> exchanger;

    FirstThread(Exchanger<Integer> exchanger) {
        this.exchanger = exchanger;
    }

    @Override
    public void run() {
        int dataToSend = 10;
        System.out.println("First thread is sending data: " + dataToSend);
        try {
            int receivedData = exchanger.exchange(dataToSend);
            System.out.println("First thread received data: " + receivedData);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}

class SecondThread implements Runnable {
    private final Exchanger<Integer> exchanger;

    SecondThread(Exchanger<Integer> exchanger) {
        this.exchanger = exchanger;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        int dataToSend = 20;
        System.out.println("Second thread is sending data: " + dataToSend);
        try {
            int receivedData = exchanger.exchange(dataToSend);
            System.out.println("Second thread received data: " + receivedData);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}

/*
        Exchanger
            - Refers to a synchronization point at which threads can pair
              and swap elements within a concurrent environment
            - java.util.Exchanger houses this functionality
            - 2 threads can call exchange() on the Exchanger object
              passing the object they want to exchange
            - these are useful in situations when 2 threads have to
              synchronize and exchange data before proceeding with their respective tasks

        Queue vs Exchanger

        Exchanger
            - Point to point communication
            - simplicity for two threads
            - synchronous
            - symmetrical exchange

        Queue
            - one to many communication
            - asynchronous
            - buffering
            - non-symmetrical exchange


 */