package com.ok.javacourse.generic_examples;

public class Box<T> {
    private T object;

    public Box(T obj){
        this.object = obj;
    }

    public T getObject() {
        return object;
    }

    public void setObject(T object) {
        this.object = object;
    }
}
