package com.ok.javacourse.exceptions;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class Main2 {
    public static void main(String[] args) {
        try {
            method1();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void method1() throws FileNotFoundException {
        method2();
    }

    public static void method2() throws FileNotFoundException{
        FileReader fileReader = new FileReader("a.txt");
    }

    public static void method3() {
//        without using throws in function signature and using throw new inside the function will throw error if you are using check exception then it will give error at compile time.
//        Check exception should use only those exceptions related to compile exception
//        to avoid that we should use uncheck exception which will be handled at runtime exception.
        throw new ArithmeticException();
    }
}
