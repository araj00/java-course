package com.ok.javacourse.multithreading;

public class DaemonThread {
    public static void main(String[] args) {
        Runnable t1 = new Thread(() -> {
              for (int i = 0; i< 1000; i++){
                  System.out.println(Thread.currentThread().getName() + " " + Thread.currentThread().getPriority() + " running");
              }
            }
        );
        Runnable t2 = new Thread(() -> {
            for (int i = 0; i< 1000; i++){
                System.out.println(Thread.currentThread().getName() + " " + Thread.currentThread().getPriority() + " running");
            }
        });

        Thread thread1 = new Thread(t1);
        Thread thread2 = new Thread(t2);

//        Priority is just used to tell scheduler to which threads to give higher priority (more time) but it can be ignored
        thread1.setPriority(Thread.NORM_PRIORITY);
        thread2.setPriority(Thread.MAX_PRIORITY);

//      In case in application, if we have daemon threads then jvm will not wait for their completions
//      Daemon threads are used for background applications as soon as other components in the application is running. After their completion, jvm will just close without waiting for their completions
//        thread2.setDaemon(true);
//        thread1.setDaemon(true);

        thread2.start();
        thread1.start();

    }
}
