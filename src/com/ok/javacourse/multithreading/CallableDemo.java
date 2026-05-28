package com.ok.javacourse.multithreading;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;

public class CallableDemo {
    public static void main(String[] args) {
        Callable<Integer> callable1 = () -> {
            Thread.sleep(1000);
            System.out.println("Task 1 executed");
            return 1;
        };
        Callable<Integer> callable2 = () -> {
            Thread.sleep(1000);
            System.out.println("Task 2 executed");
            return 2;
        };

        Callable<Integer> callable3 = () -> {
            Thread.sleep(1000);
            System.out.println("Task 3 executed");
            return 3;
        };

        List<Callable<Integer>> list = Arrays.asList(callable1, callable2, callable3);

        ExecutorService executorService = Executors.newFixedThreadPool(1 );

        try {
//            List<Future<Integer>> futures = executorService.invokeAll(list, 1, TimeUnit.SECONDS);
//            for(Future<Integer> future: futures){
//                System.out.println(future.get());
//            }

            Integer future = executorService.invokeAny(list);

            System.out.println(future);

        } catch (InterruptedException | CancellationException | ExecutionException e) {
        }

        executorService.shutdown();
        if(executorService.isShutdown()){
            System.out.println("executor is shutdown. See you later");
        }
    }
}
