package com.ok.javacourse.oops.interfaces;

public interface Animal {

    int Max_Age = 15;

    public abstract void eat();

    void sleep();

    static void info(){
        System.out.println("Animal is being called");
    }

    default void information(){
        this.eat();
    }
}
