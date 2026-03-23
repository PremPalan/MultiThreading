package com.ram.executorframework;

import java.util.SortedMap;
import java.util.concurrent.*;

/*

    By default, CompletableFuture tasks often run on daemon threads due to the use of ForkJoinPool.commonPool

You can control the thread type by providing a custom executor service.

The CompletableFuture task itself doesn’t dictate whether it’s a daemon or user thread.

 */

public class CF {
    static void main() throws ExecutionException, InterruptedException {
//        CompletableFuture<String> task1 = CompletableFuture.supplyAsync(() -> {
//            try {
//                Thread.sleep(5000);
//                System.out.println("Worker");
//            } catch (Exception e) {
//
//            }
//            return "ok";
//        });
//
//        CompletableFuture<String> task2 = CompletableFuture.supplyAsync(() -> {
//            try {
//                Thread.sleep(5000);
//                System.out.println("Worker");
//            } catch (Exception e) {
//
//            }
//            return "ok";
//        });
//
//        CompletableFuture<Void> completableFuture = CompletableFuture.allOf(task1, task2);
//        completableFuture.join();
//        System.out.println("Main");


 // *****************************************************************
        Executor executor = Executors.newFixedThreadPool(3);

        String f1 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(5000);
                System.out.println("Worker");
            } catch (Exception e) {

            }
            return "ok";
        }, executor).get();
// ******************************************************************


        CompletableFuture<String> f2 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(5000);
                System.out.println("Worker");
            } catch (Exception e) {

            }
            return "ok";
        }).thenApply(x -> x + x);
        System.out.println(f2.get());

        CompletableFuture<String> task4 = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(5000);
                System.out.println("Worker");
            } catch (Exception e) {

            }
            return "ok";
        }).orTimeout(1, TimeUnit.SECONDS).exceptionally(s -> "Timeout Occurred");
        System.out.println(task4.get());
    }
}