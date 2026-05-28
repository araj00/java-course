package com.ok.javacourse.datatype;

public class Operators {
    public static void main(Strings[] args){
        int amount = 1000;
        int profit = 900;
        int total = amount + profit;

        System.out.println(total);

        int dividend = 50;
        int divisor = 3;
        float quotient = dividend / divisor;
        System.out.println(quotient);

//        now what will happen if I change redeclare any dividend or divisor with float data type; Let's do that and see.
        int dividend2 = 50;
        float divisor2 = 3;
        float quotient2 = dividend2 / divisor2;
        System.out.println(quotient2);

//        result is now correct i.e quotient value is coming up correct after division.

//        now what if I just redeclare quotient data type from int to float type
        int dividend3 = 50;
        int divisor3 = 3;
        float quotient3 = dividend3 / divisor3;
        System.out.println(quotient3);

//        now if you look at the result of quotient2 and quotient3 then quotient3 will have value same as int value but just typecasted to float to concat with .0 as float numbers
//        wherease quotient2 will have accurate value. The reason lies in assigning value data type. So in quotient2 divisor2 is of float data type due to which doing arithmetic
//        on it results in float numbers whereas in quotient3 will have int data type in form of float type as both value (dividend3 and divisor3) are int type but will typecast to float data type
//        i.e operations on same data types will result into same data type only
//
        byte a = 10;
      a = (byte) (a + 5);

//      compound assignment operator does not need typecasting
      a += 5;
      System.out.println(a);

//      what does it really mean by precedence?
//      if you look at below x variable assignment and given the fact that post or pre increment/decrement have higher precedence than addition , subtraction, division or multiplication
//      then it does not mean to be that first ++z will be processed then z + ++z. Precedence just mean which operations will be carried out first in meanwhile operations on two operands being happened
//      so the x value will be processed like this first it will store the value of z then while adding it with ++z; it will first increase the value of z then add it with previous value of z.
//      for simple example: - int z = 3 * 4 / 5 + 4 - 1 so the processing will go like this :- 3 * ( 4 / 5) + 4 - 1

     int z = 4;
     int x = z + ++z;
     System.out.println("demonstrating precedence value of x: " +  x);

     int highestValue = Integer.MAX_VALUE + 1;
     System.out.println(highestValue);
    }
}
