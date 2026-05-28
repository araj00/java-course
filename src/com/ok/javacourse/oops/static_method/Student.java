package com.ok.javacourse.oops.static_method;

public class Student {
    private String name;
    private int age;

    private static Student student;

    public static int count;

    private Student(int age){
        this.age = age;
    }

    static{
        System.out.println("static being called");
        count++;
    }



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public static Student getInstance(int age){
        if(student == null) {
            student = new Student(age);
        }
        System.out.println("count is being increased");
        count++;
        return student;
    }
}
