
public class MyThread extends Thread{

    //naming of thread
    public MyThread(String name) {
        super(name);
    }

        // run method
//    @Override
//    public void run() {
//        for(int i=1; i<=5; i++) {
//            try {
//                Thread.sleep(1000);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//            System.out.println(i);
//        }
//    }

//    // join method
//    @Override
//    public void run() {
//            try {
//                Thread.sleep(5000);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//    }

//    // setPriority
//    @Override
//    public void run() {
//        for(int i=1; i<=5; i++) {
//            System.out.println(Thread.currentThread().getName() + " - Priority: " + Thread.currentThread().getPriority() + " - count: "+ i);
//            try {
//                Thread.sleep(100);
//            } catch (Exception e) {
//
//            }
//        }
//    }

//    // interrupt
//    @Override
//    public void run() {
//        try {
//            Thread.sleep(1000);
//            System.out.println("Thread is running");
//        } catch (Exception e) {
//            System.out.println("Thread interrupted: " + e);
//        }
//    }

//    // yield
//    @Override
//    public void run() {
//        for(int i = 0; i < 5; i++) {
//            System.out.println(Thread.currentThread().getName() + " is Running");
//            Thread.yield();
//        }
//    }

    // setPriority
    @Override
    public void run() {
        while (true) {
            System.out.println("Hello World !");
        }
    }

    public static void main(String[] args) throws InterruptedException {
//        MyThread l = new MyThread("low");
//        MyThread m = new MyThread("medium");
//        MyThread h = new MyThread("high");
//
//
//        l.setPriority(Thread.MIN_PRIORITY);
//        m.setPriority(Thread.NORM_PRIORITY);
//        h.setPriority(Thread.MAX_PRIORITY);
//
//        l.start();
//        m.start();
//        h.start();

//          MyThread t1 = new MyThread("Ram");
//        t1.join();
//        System.out.println("Hello");

//        MyThread t2 = new MyThread("Ram");
//        t2.start();
//        t2.interrupt();

//        MyThread t1 = new MyThread("Rachit");
//        MyThread t2 = new MyThread("Ram");
//        t1.start();
//        t2.start();

        MyThread myThread = new MyThread("myThread");
        myThread.setDaemon(true);
        myThread.start();
        System.out.println("Main Done");
    }
}

/*
    1) start - starts the thread
    2) run - define the task that the thread has to run
    3) sleep - makes the thread sleep for defined seconds
    4) join - waits for the thread to finish its operation
    5) setPriority - sets priority of the threads (max, normal, min) (* it only gives hint so it may or may not be
    according to the priority)
    6) interrupt - it interrupts the thread for whichever task it is performing
    7) yield - it gives chance to other threads (* this is also a hint so it may or may not be in alternate order)
    8) setDaemon - it means that if you set a thread as daemon then if the main thread end the jvm ends the execution
 */