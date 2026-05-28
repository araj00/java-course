package com.ok.javacourse.multithreading;

import java.util.concurrent.*;

public class FutureDemo {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newSingleThreadExecutor();

        Future<Integer> future = executorService.submit(() -> {
           try{
               Thread.sleep(2000);
            } catch (RuntimeException e) {
                throw new RuntimeException(e);
            }
            System.out.println("hello");
            return 21;
        });

//        using another try catch just to see whether future will interrupt or not in running given .cancel(false) by using print hello in above function
        try {
            Thread.sleep(1000);
        } catch (InterruptedException| RuntimeException e) {

        }
        future.cancel(false);
        try {
            Integer i = future.get(1, TimeUnit.SECONDS);
            System.out.println(i);
        } catch (InterruptedException | ExecutionException | CancellationException | TimeoutException e) {
            System.out.println(e);
        }
        System.out.println(future.isCancelled());
        System.out.println(future.isDone());

        executorService.shutdown();
    }
}
