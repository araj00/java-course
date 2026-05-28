package com.ok.javacourse.multithreading;

class Counter{
    private int counter;

    public Counter(){
        this.counter = 0;
    }

    public synchronized void incrementCounter(){
        this.counter++;
    }

    public int getValue(){
        return this.counter;
    }
}

class MyThread extends Thread{
    private Counter counter;
    public MyThread(Counter counter){
        this.counter = counter;
    }

    @Override
    public void run(){
        for(int i = 0; i < 1000; i++){
            this.counter.incrementCounter();
        }
    }
}

public class SynchronisedDemo {


    public static void main(String[] args) throws InterruptedException {
        Counter ctr = new Counter();
        MyThread t1 = new MyThread(ctr);
        MyThread t2 = new MyThread(ctr);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("the fincal counter value is " + ctr.getValue());
    }
}
