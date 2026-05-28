package com.ok.javacourse.multithreading;

import java.util.concurrent.*;

public class CyclicBarrierDemo {
    public static void main(String[] args) {
      final int numberOfServices = 3;
      ExecutorService executorService = Executors.newFixedThreadPool(3);
      CyclicBarrier barrier = new CyclicBarrier(numberOfServices, () -> System.out.println("All subsystem are up and running."));

      executorService.submit(new Subsystem("Web server", 3000, barrier));
      executorService.submit(new Subsystem("Database Server", 2000, barrier));
      executorService.submit(new Subsystem("Cache server", 6000, barrier));

      executorService.shutdown();
    }
}

class Subsystem implements Callable<String>{

    private final String name;
    private final int initializationTime;
    private final CyclicBarrier barrier;

    public Subsystem(String name, int initializationTime, CyclicBarrier barrier){
      this.name = name;
      this.initializationTime = initializationTime;
      this.barrier = barrier;
    }
    @Override
    public String call() throws Exception{
        System.out.println(name + " system has been started and setting up");
        Thread.sleep(initializationTime);
        System.out.println(Thread.currentThread().getName() + " is waiting at barrier.");
        barrier.await();
        return "Ok";
    }
}
