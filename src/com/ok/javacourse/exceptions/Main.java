package com.ok.javacourse.exceptions;

import com.ok.javacourse.oops.encapsulation.Student;

public class Main {
    public static void main(String[] args) {
        int[] a = {10,20,30,40};
        int[] b = {10,2,0,5};

//        for(int i=0; i< a.length;i++){
        for(int i =0; i < 10;i++) {
            try {
                System.out.println(divide(a[i], b[i]));
            } catch(ArrayIndexOutOfBoundsException e){
                System.out.println(e.getMessage());
            }
        }

        System.out.println("Good Job");
    }

    public static int divide(int a, int b){
        try{
//          this will give nullpointerexception
//            Student student = null;
//            student.setAge(12);
//            System.out.println(student.getAge());
            return a / b;
//          If there is multiple catch then make sure those catch follows hierarchy of exceptions. Otherwise if you place parent exception first and then child exception there it will throw error.
//          Types in multi-catch must be disjoint:
//        }
//        catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
//            System.out.println(e.getMessage());
//            return -1;
        } catch(Exception e){
            System.out.println(e.getMessage());
            return -1;
        }
    }


}
