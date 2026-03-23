package com.ram.executorframework;

import java.util.concurrent.*;

// can also be done with Runnable interface
// to do with runnable replace callable with runnable and resolve errors manually

public class Main7 {
    static void main() throws InterruptedException {

        int numberOfServices = 3;

        ExecutorService executorService = Executors.newFixedThreadPool(numberOfServices);
        CountDownLatch latch = new CountDownLatch(numberOfServices);

        Future<String> submit1 = executorService.submit(new DependentService(latch));
        Future<String> submit2 = executorService.submit(new DependentService(latch));
        Future<String> submit3 = executorService.submit(new DependentService(latch));
        latch.await();

        System.out.println("Main");
        executorService.shutdown();

    }
}

class DependentService implements Callable<String> {

    private final CountDownLatch latch;

    public DependentService(CountDownLatch latch) {
        this.latch = latch;
    }

    @Override
    public String call() throws Exception {
        try {
            System.out.println(Thread.currentThread().getName() + " service started.");
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            latch.countDown();
        }
        return "ok";
    }
}