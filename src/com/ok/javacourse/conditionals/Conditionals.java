package com.ok.javacourse.conditionals;

public class Conditionals {
    public static void main(String[] strings) {
//        Scanner scn = new Scanner(System.in);
//        System.out.println("enter number a");
//        int a = scn.nextInt();
//
//        if(a % 2 == 0){
//            System.out.println("it is an even number");
//        }
//        else{
//            System.out.println("it is an odd number");
//        }
//
//scn.close();
        char a = 'a';

        switch(a){
            case ' ': System.out.println("It is a spacebar");
            break;
            case 'a' : System.out.println("It is a letter");
            break;
        }


        int[] newArray = new int[9];

        newArray[0] = 1;
        newArray[2] = 3;

//        forEach method
        for(int i: newArray){
            System.out.println(i);
        }

//        jagged arrays
        int [][] doubleArray = new int[2][];

        doubleArray[0] = new int[3];
        doubleArray[1] = new int[1];

        doubleArray[0][1] = 5;
        doubleArray[1][0] = 9;

        for(int[] i: doubleArray){
            for(int j: i){
                System.out.println(j);
            }
        }
    }
}