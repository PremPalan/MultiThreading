package com.ram.executorframework;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;

public class Main4 {
    static void main() throws InterruptedException, ExecutionException {
        ExecutorService executorService = Executors.newFixedThreadPool(2);

        Callable<Integer> callable = () -> 1;
        Callable<Integer> callable1 = () -> 2;
        Callable<Integer> callable2 = () -> 3;

        List<Callable<Integer>> list = Arrays.asList(callable, callable1, callable2);

        List<Future<Integer>> futures = executorService.invokeAll(list);

        for (Future<Integer> future : futures) {
            System.out.println(future.get());
        }

        executorService.shutdown();
        System.out.println("Hello world");
    }
}
