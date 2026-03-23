package com.ram.executorframework;

class SharedObj {
    private volatile boolean flag = false;

    public void setFlagTrue() {
        System.out.println("Writer thread made the flag true now");
        flag = true;
    }

    public void printIfFlagTrue() {
        while (!flag) {
            Thread.onSpinWait();
            // do nothing
        }
        System.out.println("Flag is true !");
    }
}

public class VolatileExample {
    static void main(String[] args) {
        SharedObj sharedObj = new SharedObj();
        Thread writerThread = new Thread(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            sharedObj.setFlagTrue();
        });

        Thread readerThread = new Thread(sharedObj::printIfFlagTrue);

        writerThread.start();
        readerThread.start();
    }
}
