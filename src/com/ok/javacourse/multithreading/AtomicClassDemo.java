package com.ok.javacourse.multithreading;

import java.util.concurrent.atomic.AtomicInteger;

public class AtomicClassDemo {
    public static void main(String[] args) throws InterruptedException {
      AtomicCounter atomicCounter = new AtomicCounter();

      Thread thread1 = new Thread(atomicCounter::changeCounterValue);
      Thread thread2 = new Thread(atomicCounter::changeCounterValue);

      thread1.start();
      thread2.start();

      thread1.join();
      thread2.join();

      System.out.println("The final value is " + atomicCounter.getCounterValue());
    }

}

class AtomicCounter{
    private AtomicInteger counterValue = new AtomicInteger(0);

    public int getCounterValue() {
     return  counterValue.get();
    }

    public void changeCounterValue(){
        for (int i = 0; i < 1000; i++){
            counterValue.incrementAndGet();
        }
    }
}
