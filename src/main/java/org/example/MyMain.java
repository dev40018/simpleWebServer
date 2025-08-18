package org.example;

import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

public class MyMain {

    private static final Random RANDOM = new Random();

    public static void main(String[] args) {
        final MyMain main = new MyMain();

        final Semaphore semaphore = new Semaphore(3);
        var NUMBER_OF_THREADS = 99;

        //+1 is for tracker thread
        try(var executor = Executors.newFixedThreadPool(NUMBER_OF_THREADS + 1)){
            for (int i = 0; i < NUMBER_OF_THREADS ; i++) {
                executor.submit(() -> {
                    main.tryAcquire(semaphore); // each thread is trying to acquire our semaphore
                });
            }
            //this is a thread to track queue length
            executor.submit(() -> {
                while (true){
                    Thread.sleep(1000);
                    //It provides insight into estimation not accurate how many threads are queued up waiting for access to a resource that the semaphore is controlling.
                    System.out.println("Current Queue length: " + semaphore.getQueueLength());
                }
            });
        }

    }
    private void tryAcquire(Semaphore semaphore){
        try{
            semaphore.acquire();
            Thread.sleep(RANDOM.nextInt(1000)); // Random sleep up to 1s
            semaphore.release();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
