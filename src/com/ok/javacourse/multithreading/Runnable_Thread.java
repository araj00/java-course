package com.ok.javacourse.multithreading;

public class Runnable_Thread implements Runnable{
    @Override
    public void run() {
        for(int i=0;i<10000;i++){
            System.out.println("Thread2: " + Thread.currentThread().getName());
//          Yield gives the scheduler a hint to pause the current thread and give another thread chance
            Thread.yield();
        }
    }
}