package multithreading.sequential;

import lombok.SneakyThrows;

public class DaemonUserThreadDemo {
    public static void main(String[] args) {
        Thread bg = new Thread(new DaemonHelper(), "daemon-helper");
        bg.setDaemon(true);
        Thread userThread = new Thread(new UserThreadHelper(), "user-thread");
        bg.start();
        userThread.start();
    }
}

class DaemonHelper implements Runnable {
    @SneakyThrows
    @Override
    public void run() {
        int count = 0;
        while (count < 500) {
            Thread.sleep(1000);
            count++;
            System.out.println("Daemon helper running: " + count);
        }
    }
}

class UserThreadHelper implements Runnable {

    @SneakyThrows
    @Override
    public void run() {
        Thread.sleep(5000);
        System.out.println("User thread done with execution");
    }
}
