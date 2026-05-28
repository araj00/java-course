package com.ok.javacourse.oops.inheritance;

public class Child extends Parent{
    public Child(){
        super(); // super method is used to call the constructor of the immediate super class in case of hierarchical inheritance
        System.out.println("Child method called");
    }
}
