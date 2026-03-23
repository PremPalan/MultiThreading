package com.ram.executorframework;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main6 {
    static void main() {
        Executors.newFixedThreadPool(2);
        ExecutorService executorService = Executors.newCachedThreadPool();
    }
}
