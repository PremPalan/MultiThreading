package com.ram.corejava;

public class Counter {

    private int count = 0;

    // synchronized (keyword) - used in function declaration synchronizes whole function
//    public synchronized void increment() {
//        count++;
//    }

    // synchronized block synchronizes particular part of the code
    public void increment() {
        synchronized (this) {
            count++;
        }
    }

    public int getCount() {
        return count;
    }
}
