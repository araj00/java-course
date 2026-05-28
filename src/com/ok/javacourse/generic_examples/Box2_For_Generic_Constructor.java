package com.ok.javacourse.generic_examples;

public class Box2_For_Generic_Constructor {
//  Generic constructor code example in this generic constructor we are telling only constructor to be generic not the whole class is generic
    public <T> Box2_For_Generic_Constructor(T item){

    }

    public static void main(String[] args) {
        Box2_For_Generic_Constructor box2 = new Box2_For_Generic_Constructor("23");
        Integer[] array1 = {1,2,3};
        box2.printArrays(array1);
    }
//  Generic method code example
    public  <T> void printArrays(T[] arrays){
        for(T i: arrays){
            System.out.println(i);
        }
    }

}
