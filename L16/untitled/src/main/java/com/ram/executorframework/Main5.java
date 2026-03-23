package com.ram.executorframework;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class Main5 {
    static void main() {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
//        scheduler.schedule(
//                () -> System.out.println("Task executed after 5 second delay"),
//                5,
//                TimeUnit.SECONDS
//        );

//        scheduler.scheduleAtFixedRate(
//                () -> System.out.println("Task executed after 5 second delay"),
//                5,
//                5,
//                TimeUnit.SECONDS
//        );

        ScheduledFuture<?> scheduledFuture = scheduler.scheduleWithFixedDelay(
                () -> System.out.println("Task executed after 5 second delay"),
                5,
                5,
                TimeUnit.SECONDS
        );

        scheduler.schedule(() -> {
            System.out.println("Initiating shutdown...");
            scheduler.shutdown();
        }, 20, TimeUnit.SECONDS);
    }
}
