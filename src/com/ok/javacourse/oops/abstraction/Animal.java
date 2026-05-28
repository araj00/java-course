package com.ok.javacourse.oops.abstraction;

public abstract class Animal {

    private int age;

    public abstract void sayHello();

    protected Animal(int age){
        this.age = age;
    }

    void sleep(){
        System.out.println("...zzz");
    }
}
