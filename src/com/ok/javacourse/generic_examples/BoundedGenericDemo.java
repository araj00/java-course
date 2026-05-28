package com.ok.javacourse.generic_examples;

import java.util.ArrayList;
import java.util.List;

public class BoundedGenericDemo {
    public static void main(String[] args) {

        List<? super Integer> list = new ArrayList<>();
        list.add(1);


    }
//    wild card "?" is used for reading objects and when we don't know what type the variable will be.
// super helps to create a lower bound means super Integer tells that Integer type is the lower type for the given generic
//    extends helps to create a upper bound means
    public static void sum(List<? super Integer> numbers){
        double sum = 0;
        for(Object i: numbers){
            System.out.println("object value" + i);
        }
    }

//    public static double sum(List<? extends Number> numbers){
//        double sum = 0;
//        for(Number i: numbers){
//            sum+= i.doubleValue();
//        }
//        return sum;
//    }
}