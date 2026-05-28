package com.ok.javacourse.overloading_and_signatures;

public class Overloading_And_Signatures {
    public static void main(String[] args){

        int[] newArray = {1,2,45,-9};

        sumOfArray(newArray);
        int a = 9;
        float b = 8;

        System.out.println(sum(a, (int) b));
        System.out.println(sum(a, b));
        System.out.println(sum(a, (int)b, 89));


    }

    public static void sumOfArray(int[] arr){
        int sum = 0;
        for(int i: arr){
            sum+=i;
        }

        System.out.println(sum);
    }

    //   Example of variable number of arguments:-

    private static int sum(int ...a){
        System.out.println("calling from variable number of arguments function");
        int sum = 0;
        for(int i: a){
            sum+=i;
        }

        return sum;
    }

//    example of overloading:- two functions with same name still no error.
    public static int sum(int a, int b){
        System.out.println("sum function with int data type");
        return a + b;
    }

    public static float sum(float a, float b){
        System.out.println("sum function with float data type");
        return a + b;
    }

//   what is signature? signature consists of function name, number of parameters along with its data type.
//   so to do overloading on function it is required to have different signature either by changing the data type of the parameters or adding a new parameter
}