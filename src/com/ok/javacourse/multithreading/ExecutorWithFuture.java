package com.ok.javacourse.multithreading;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecutorWithFuture {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Future<Integer> submit = executor.submit(() -> 42);
//       isDone() function never meant to be completion of task but could also be true if the task is terminalted.
//       You can get the hint from the following code like if isDone() was related to the completion of task
//        then .get() function would never have tendency to throw exception. To avoid it that's why we have to use try-catch


        System.out.println(submit.get());
//      The reason isDone() function with if is written below .get() waits for the task to be completed then move further
        if(submit.isDone()){
                System.out.println("Task is completed and its returned value is: " + submit.get());
        }
        executor.shutdown();

    }
}
