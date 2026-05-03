package multithreading.executors_service.callable;

import java.util.concurrent.*;

public class CallableDemo {
    public static void main(String[] args) throws ExecutionException, InterruptedException, TimeoutException {
        var service = Executors.newSingleThreadExecutor();
        Future<Integer> res = service.submit(new ReturnValueTask());
//        System.out.println("Res returned: " + res.get(1, TimeUnit.SECONDS)); // wait for 1 sec before trying to get result
        System.out.println("Res returned: " + res.get(4, TimeUnit.SECONDS));
        service.shutdown();
    }
}

class ReturnValueTask implements Callable<Integer> {
    @Override
    public Integer call() throws Exception {
        Thread.sleep(3000);
        return 12;
    }
}

