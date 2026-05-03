package multithreading.concurrent_collections;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;

public class CopyOnWriteArrayDemo {
}

class Simulation {
    final List<Integer> l;

    Simulation() {
        this.l = new CopyOnWriteArrayList<>();
        this.l.addAll(Arrays.asList(0, 0, 0, 0, 0, 0, 0));
    }

    void simulate() {
        Thread t1 = new Thread(new WriteTask(l));
        Thread t2 = new Thread(new WriteTask(l));
        Thread t3 = new Thread(new WriteTask(l));
        Thread t4 = new Thread(new ReadTask(l));

        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }

    public static void main(String[] args) {
        new Simulation().simulate();
    }
}

class ReadTask implements Runnable {
    final List<Integer> l;

    ReadTask(List<Integer> l) {
        this.l = l; // FIX
    }

    @Override
    public void run() {
        while (true) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(l);
        }
    }
}

class WriteTask implements Runnable {
    final List<Integer> l;
    final Random random = new Random();

    WriteTask(List<Integer> l) {
        this.l = l; // FIX
    }

    @Override
    public void run() {
        while (true) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            l.set(random.nextInt(l.size()), random.nextInt(10));
        }
    }
}