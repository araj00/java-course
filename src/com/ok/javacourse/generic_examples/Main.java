package com.ok.javacourse.generic_examples;

public class Main {
    public static void main(String[] args) {
//      you can typecast the primitive data type but not Object(which is a class) type. By default any class in java extends Object
        Box<Integer> box = new Box<>(1);
        int value = box.getObject();
        System.out.println(value); // this will give exception on runtime.

//      Now to solve this, we use generic so that it can give error on compile time
//      syntax for generics:- class<T>

//      Example of generic interface
        Generic_Class_Container<String> map = new Generic_Class_Container<>();
        map.add("Hello");
        System.out.println(map.get());
    }
}
