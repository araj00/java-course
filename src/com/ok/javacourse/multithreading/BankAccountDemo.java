package com.ok.javacourse.multithreading;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class BankAccount {
    private int balance = 100;

    private final Lock lock = new ReentrantLock();

    // There are other two methods like lock.lock and lock.lockinterruptibly() both looks similar but have
//    differences that is lockinterruptibly have the ability to be interrupted and throw interruptexception error
//    while lock() method even after getting interrupted does not throw any exception
    public void withdraw(int amount){
        System.out.println(Thread.currentThread().getName() + " attempting to withdraw amount " + amount);
        try {
            if(lock.tryLock(1, TimeUnit.SECONDS)){
              try{
                  if(this.balance >= amount){
                      System.out.println(Thread.currentThread().getName() + " withdrawing money");
                      Thread.sleep(5000);
                      balance -= amount;
                      System.out.println("Withdrawn successfully." + "Remaining balance is " + balance);
                  }
                  else{
                      System.out.println(Thread.currentThread().getName() + " insufficient balance ");
                  }
              }finally{
                lock.unlock();
              }
            }else{
                System.out.println(Thread.currentThread().getName() + "could not acquire the lock, will try later");
            }
        } catch (InterruptedException e) {
            System.out.println("Interrupted Exception " + e);
            Thread.currentThread().interrupt();

        }
    }
}

public class BankAccountDemo{
    public static void main(String[] args) throws InterruptedException {
        BankAccount sbi = new BankAccount();
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                sbi.withdraw(50);
            }
        };

        Thread t1 = new Thread(runnable);
        Thread t2 = new Thread(runnable);

        t1. start();
        Thread.sleep(9000);
        t2.start();

        t1.join();
        t2.join();
    }
}

