package com.ok.javacourse.multithreading;

import java.util.concurrent.*;

public class CountDownLatchDemo {
    public static void main(String[] args) throws InterruptedException {
        final int numberOfFixedThread = 3;
        ExecutorService executorService = Executors.newFixedThreadPool(numberOfFixedThread);
        CountDownLatch latch = new CountDownLatch(3);

//        Future<String> future1 = executorService.submit();
//        Future<String> future2 = executorService.submit();
//        Future<String> future3 = executorService.submit();

// without countdownlatch we were using future.get() to await the current thread for further processing of instructions in code.
// But countdownlatch makes it even more easier. with single command.

//        try {
//            future1.get();
//            future2.get();
//            future3.get();
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        } catch (ExecutionException e) {
//            throw new RuntimeException(e);
//        }


        executorService.submit(new DependentService(latch));
        executorService.submit(new DependentService(latch));
        executorService.submit(new DependentService(latch));
        latch.await();

        System.out.println("All dependent services completed. Main service now running");
        executorService.shutdown();
    }


}

class DependentService implements Callable<String>{
    private final CountDownLatch latch;

    public DependentService(CountDownLatch latch){
        this.latch = latch;
    }

    @Override
    public String call() throws Exception {
        try{
            System.out.println(Thread.currentThread().getName() + " service started");
            Thread.sleep(1000);
        }finally {
           latch.countDown();
        }
        return "Ok";
    }
}
