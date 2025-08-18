package org.example.serverico;

import java.util.Random;
import java.util.concurrent.Executors;

public class RunningIt {
    private static final int NUMBER_OF_REQUESTS = 1000;
    public static void main(String[] args) {

        final Server server = new Server();
        final Random random = new Random();
        try(var executor = Executors.newFixedThreadPool( NUMBER_OF_REQUESTS)){
            for (int i = 0; i < NUMBER_OF_REQUESTS; i++) {
                executor.submit(() -> {
                    try{
                        while(!server.tryLogin()){
                            Thread.sleep(random.nextInt(1000));
                        }
                        //simulate a work
                        Thread.sleep(random.nextInt(1000));
                        server.logout();
                    }catch (InterruptedException e){
                        throw new RuntimeException(e.getCause());
                    }
                });
            }
        }
    }
}
