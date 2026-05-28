package com.ok.javacourse.multithreading;

public class NameTheThread extends Thread {
    public NameTheThread(String name){
        super(name);
    }

    @Override
    public void run()  {
        System.out.println("hello from " + Thread.currentThread().getName());
    }
}
