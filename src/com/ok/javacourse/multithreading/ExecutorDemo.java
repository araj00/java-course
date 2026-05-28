package com.ok.javacourse.multithreading;

import java.sql.Time;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class ExecutorDemo {
    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();
        ExecutorService executor = Executors.newFixedThreadPool(9);

        for(int i = 0; i < 9; i++){
            final long finalI = i;
            Future<?> future = executor.submit(() -> {
                long output = factorial(finalI);
                System.out.println(output);
            });
        }

        executor.shutdown();

        executor.shutdownNow();

        try{
            executor.awaitTermination(1, TimeUnit.SECONDS);
        }catch(InterruptedException e){
            System.out.println(e.getMessage());
        }

        System.out.println("The total time taken: " + (System.currentTimeMillis() - startTime));
    }

    public static long factorial(long i){
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        int sum = 1;
        for (int l = 1; l <= i; l++){
            sum*= l;
        }
        return sum;
    }
}
