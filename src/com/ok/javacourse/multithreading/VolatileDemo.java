package com.ok.javacourse.multithreading;

public class VolatileDemo {
    public static void main(String[] args) {
        SharedObj obj = new SharedObj();
        Thread thread1 = new Thread(() -> {
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            obj.writeSharedObject();
        });

        Thread thread2 = new Thread(obj::readSharedObject);

        thread1.start();
        thread2.start();
    }
}

// Why did volatile come into picture? Each thread have their own cache in which they store the value while working on it. So, if any other thread change the value that thread had cached
// it will not know about it and will keep reference to its cached value. That's why volatile keyword helps to notify the thread about the value change in main memory to the threads that have been working using it.

class SharedObj{
    private volatile boolean flag = false;

    public void writeSharedObject(){
        System.out.println("Flag is set to true now !");
        flag = true;
    }

    public void readSharedObject(){
        while(!flag){
//            do nothing.
        }
        System.out.println("flag has been set to true recently");
    }
}
