package com.ok.javacourse.multithreading;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteLockDemo {
    private int counter = 1;

    private final ReadWriteLock readwriteLock = new ReentrantReadWriteLock();

    private final Lock readLock = readwriteLock.readLock();

    private final Lock writeLock = readwriteLock.writeLock();

    public void increment(){
        writeLock.lock();
        try {
            System.out.println(Thread.currentThread().getName() + " incremented the counter");
            counter++;
            Thread.sleep(500);
        }catch (InterruptedException e) {
            throw new RuntimeException(e);
        }finally {
            writeLock.unlock();
        }
    }

    public int getTheValue(){
        readLock.lock();
        try{
            System.out.println(Thread.currentThread().getName() + " reading the value");
            return counter;
        }finally {
            readLock.unlock();
        }
    }

    public static void main(String[] args) {
        ReadWriteLockDemo counter = new ReadWriteLockDemo();

        Thread t1 = new Thread(){
            @Override
            public void run() {
                for (int i = 0; i < 10; i++){
                    counter.getTheValue();
                }
            }
        };

        Thread t2 = new Thread(){
            @Override
            public void run() {
                for (int i = 0; i < 10; i++){
                    counter.getTheValue();
                }
            }
        };

        Thread t3 = new Thread(){
            @Override
            public void run() {
                for (int i = 0; i < 10; i++){
                    counter.increment();
                }
            }
        };

        t1.start();
        t2.start();
        t3.start();

        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Final value of counter:- " + counter.getTheValue());
    }
}
