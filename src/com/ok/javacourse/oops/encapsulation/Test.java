package com.ok.javacourse.oops.encapsulation;

public class Test {
    public static void main(String[] args){
        Student student1 = new Student("Aman raj", 13);

        student1.setAge(12);
        System.out.printf("%d %s \n",student1.getAge(), student1.getName());

        Student student2 = new Student(12);
        System.out.println(student2.getAge());
        System.out.println(student2.getName());
    }

}
