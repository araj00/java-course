package com.ok.javacourse.generic_examples;

public class Generic_Class_Container<T> implements Container<T>{

    private T value;

    @Override
    public void add(T value) {
        this.value = value;
    }

    @Override
    public T get() {
        return this.value;
    }

}
