package com.ok.javacourse.oops.encapsulation;

public class Student {
//    encapsulation basically means hiding the variables of class instance and avoid assigning value to variables directly.
//    Encapsulation is applied using access modifiers i.e private, protected and public
    private String name;
    private int age;

// the below method is a constructor of the Student class. To define constructor use public with name of Class.

    public Student(String name, int age){
        this.name = name;
        this.age = age;
    }

// we can define multiple constructor to overload the existing constructor.

    public Student(int age){
        if(age < 0){
            age = 0;
        }
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if(age <= 0){
            age = 0;
        }
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
