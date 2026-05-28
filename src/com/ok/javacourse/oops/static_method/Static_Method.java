package com.ok.javacourse.oops.static_method;

public class Static_Method {
//    Static method can be applied to variable, method, blocks and nested blocks
public static void main(String[] args) {
//    by making constructor a private means no object can be created of that class.
//    when class is loaded in the memory while compiling the code the static value is initialized
    Student student = Student.getInstance(12);
//  There is a pattern called singleton pattern which means there will just a single object of a class irrelevance of class being called many times.
    Student student1 = Student.getInstance(10);

    System.out.println(student.getAge());
    System.out.println(student1.getAge());
    System.out.println(Student.count);

}
}
