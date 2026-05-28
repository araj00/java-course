package com.ok.javacourse.multithreading;

import javax.naming.Name;

public class ThreadDemo {
//  there are two ways to define thread in java:-
//   1. By using Thread and then extends the existing class with thread class. Then override the run method and then use .start() method of the extended class to run it.
//   2. By using runnable and then implements the existing class. To use runnable thread, we need to create new thread and pass the object of runnable class in its consturctor and then call .start() method on new thread.
    public static void main(String[] args) throws InterruptedException {
        Thread2 thread2 = new Thread2();
        System.out.println(thread2.getState());
        thread2.start();
        System.out.println(thread2.getState());

        Thread.sleep(1000);
        System.out.println(thread2.getState());

//     interrupts woke the thread from wait or sleep by throwing interrupted
        thread2.interrupt();

//      join tells the thread(here it is main) to wait for the calling thread to wait for its completion.
        thread2.join();
        System.out.println(thread2.getState());

        NameTheThread thread = new NameTheThread("My thread");
        thread.start();




        Runnable_Thread thread3 = new Runnable_Thread();
        new Thread(thread3).start();
        Runnable_Thread thread4 = new Runnable_Thread();
        new Thread(thread4).start();
        for(int i = 0; i < 10000; i++){
            System.out.println("Hello world");
        }


    }
}
