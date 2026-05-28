package com.ok.javacourse.oops.abstraction;

public class Dog extends Animal{

    public Dog(int age){
        super(age);
    }

    @Override
    public void sayHello(){
        System.out.println("woof");
    }
}
