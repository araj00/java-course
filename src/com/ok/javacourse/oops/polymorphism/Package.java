package com.ok.javacourse.oops.polymorphism;

import com.ok.javacourse.oops.abstraction.Animal;

public class Package extends Animal {

    protected Package(int age) {
        super(age);
    }

    @Override
    public void sayHello() {
        System.out.println("ooo");
    }
}
