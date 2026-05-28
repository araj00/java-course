package com.ok.javacourse.multithreading;

public class Thread2 extends Thread{
    @Override
    public void run() {
            System.out.println("Thread2: " + Thread.currentThread().getName());
            System.out.println(this.getState());
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                System.out.println("Sleep interrupted " + e);
            }
        }
}
