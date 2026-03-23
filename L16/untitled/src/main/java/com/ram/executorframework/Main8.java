package com.ram.executorframework;

import java.util.concurrent.*;

// can also be done with Runnable interface
// to do with runnable replace callable with runnable and resolve errors manually

public class Main8 {
    static void main() throws InterruptedException {

        int numberOfServices = 3;

        ExecutorService executorService = Executors.newFixedThreadPool(numberOfServices);
        CyclicBarrier barrier = new CyclicBarrier(numberOfServices);

        Future<String> submit1 = executorService.submit(new DependentServices(barrier));
        Future<String> submit2 = executorService.submit(new DependentServices(barrier));
        Future<String> submit3 = executorService.submit(new DependentServices(barrier));

        System.out.println("Main");
        executorService.shutdown();

    }
}

class DependentServices implements Callable<String> {

    private final CyclicBarrier barrier;

    public DependentServices(CyclicBarrier barrier) {
        this.barrier = barrier;
    }

    @Override
    public String call() throws Exception {

        System.out.println(Thread.currentThread().getName() + " service Started.");
        Thread.sleep(1000);
        System.out.println(Thread.currentThread().getName() + " is waiting at the barrier");
        barrier.await();

        return "ok";
    }
}