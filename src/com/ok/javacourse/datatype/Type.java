package com.ok.javacourse.datatype;

public class Type {
    public static void main (String[] args) {
        byte age = 3;
        short age2 = 569;
        int age3 = 23456;

        long age4 = 1234569;

//       If I declare age4 value out of its bounded range then it will throw error. Why??
//       age4 =  2147483649;
//       reason is when we assign any value to data type long it is considered as int type and if that integer value is exceeded out of its bounded range then long throws error
//       solution:- add 'L' at the end of the digit to indicate long data type it is long number
       age4 = 2147483649L;
        System.out.println("byte age " + age);
        System.out.println("short age2 " + age2);
        System.out.println("int age3 " + age3);
        System.out.println("long age4 " + age4);

//      Range of primitive data types

        System.out.println("Min Range of byte " + Byte.MIN_VALUE);
        System.out.println("Max Range of byte " + Byte.MAX_VALUE);

        System.out.println("Min Range of short " + Short.MIN_VALUE);
        System.out.println("Max Range of short " + Short.MAX_VALUE);

        System.out.println("Min Range of int " + Integer.MIN_VALUE);
        System.out.println("Max Range of int " + Integer.MAX_VALUE);

        System.out.println("Min Range of long " + Long.MIN_VALUE);
        System.out.println("Max Range of long " + Long.MAX_VALUE);

        System.out.println("Min Range of float " + Float.MIN_VALUE);
        System.out.println("Max Range of float " + Float.MAX_VALUE);

        System.out.println("Min Range of double " + Double.MIN_VALUE);
        System.out.println("Max Range of short " + Double.MAX_VALUE);

        System.out.println("Min Range of char " +  (int) Character.MIN_VALUE);
        System.out.println("Max Range of char " +  (int) Character.MAX_VALUE);

        float amount = 122.333333333f;
        double amount2 = 2333.2333333232329393920;

        System.out.println(amount);
        System.out.println(amount2);

//        typecasting of char to int and vice-versa
        int valueOfA = 'A';
        System.out.println("int value of A: " + valueOfA);

        char Character = 1003;
        System.out.println("value of Character: " + Character);

//        implicit or say automatic conversion
        int valueA = 45;
        long valueB = valueOfA;
        float valueD = valueB;

        char valueC = (char) valueA;

        System.out.println(valueA);
        System.out.println(valueB);
        System.out.println(valueC);
        System.out.println(valueD);

//        can float save the long max value? Ans: - Yes But how. Because float supports scientific notation
        float longValue = Long.MAX_VALUE;
        System.out.println(longValue);

//        what if I give any variable of specific data type, suppose int data type, more than int max value
      int moreThanIntegerValue = Integer.MAX_VALUE + Integer.MAX_VALUE + 8;
      System.out.println(moreThanIntegerValue);
//      result is if any variable of data type is assigned value out of its range then it will loop in opposite sign of the value it supports on its scale in int data type it will be from Integer.MIN_VALUE to Integer.MAX_VALUE

//        to understand implicit conversion, It is required to understand the difference between assignment of literals and value to a variable;
//        so basically if you are assigning a variable with literals then no matter what is the data type of the literal it will be automatically
//        converted into the data type same as that variable whereas it is required to typecast the value same as variable.
//        For Example:-

     int charPosition = 90;
     char ascii = (char) charPosition;
     char ascii2 = 90;
     System.out.println("showing the implicit version: ascii - " + ascii + " , ascii2 - " + ascii2);

// to understand typecasting it is very important to know about narrowing and widening version

//     widening version:- It is about assigning value to large size of data types from smaller data type.
     char letter = 'A';
     int charAPosition = letter;
     System.out.println(charAPosition);

//     narrowing version:- It is about assigning value to smaller data type from large data type by explicitly typecasting to the smaller data otherwise it will throw error.

     int value = 89;
     char randomLetter = (char) value;

     System.out.println(randomLetter);

     }
}

