package multithreading.sequential;

public class ExtendsThreadExample extends Thread {
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new ExtendsThreadOne();
        Thread t2 = new ExtendsThreadOne();
        t1.start();
        t2.start();
        t1.join();
        t2.join();
    }
}


class ExtendsThreadOne extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 9; i++) {
            System.out.println(Thread.currentThread().getName() + ": " + i);
        }
    }
}

class ExtendsThreadTwo extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 9; i++) {
            System.out.println(Thread.currentThread().getName() + ": " + i);
        }
    }
}