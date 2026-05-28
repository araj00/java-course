package com.ok.javacourse.collections_tutorials.Vectors;

import java.util.Vector;

public class Main {
    public static void main(String[] args) {
/**
 * By default vector have capacity of 10 and on exceeding it, it gets increased by double of previous
 */
        Vector<Integer> vect = new Vector<>(5,1);
        vect.add(1);
        vect.add(2);
        vect.add(3);
        vect.add(4);
        vect.add(5);
        System.out.println(vect.capacity());
        vect.add(6);
        System.out.println(vect.capacity());
        System.out.println(vect);

        vect.clear();
        System.out.println(vect);


        Thread t1 = new Thread(() -> {
            for(int i = 0; i< 1000; i++){
                vect.add(i);
            }
        });

        Thread t2 = new Thread(() -> {
            for(int i = 0; i< 1000; i++){
                vect.add(i);
            }
        });

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("The capacity of vector is: " + vect.capacity());
    }
}
