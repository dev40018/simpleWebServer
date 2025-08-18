package org.example.serverico;

import java.util.concurrent.Semaphore;

public class Server {


    private final Semaphore semaphore;
    // number of users that server can handle
    private static final int NUMBER_OF_AVAILABLE_USERS = 100;

    public Server(){
        semaphore = new Semaphore(NUMBER_OF_AVAILABLE_USERS);
        new Thread(this::checkStatus).start();

    }

    public void checkStatus(){
        while (true){
            try {
                Thread.sleep(1000);
                // if there is no permits left, it shows there are 100 users on our server
                System.out.println(NUMBER_OF_AVAILABLE_USERS - semaphore.availablePermits());
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    //try to acquire a semaphore
    public boolean tryLogin(){
        //tryAcquire() doesn't block, if there is a available permit, it will acquire it
        // if not available it returns false
        return semaphore.tryAcquire();
    }
    public void logout(){
        semaphore.release();
    }
}
