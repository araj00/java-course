package com.ok.javacourse.datatype;

public class Strings {
    public static void main(String[] args){
        String name = "Aman Raj";
        String nickName = new String("Golu");

        String age = "18";
        String age2 = "18";

        System.out.println(name == nickName);

        String lowerCaseName = lowerTheString(nickName);
        System.out.println(nickName);
        System.out.println(lowerCaseName);

        System.out.println(nickName.compareTo(name));
        System.out.println(nickName.compareToIgnoreCase(name));

        String amount = String.valueOf(100);
        System.out.println(amount);

//        similarly to see the other methods of String just declare a string variable then put '.' at end of the variable. IDE will give all available options.
    }
    public static String lowerTheString(String a){
        a = a.toLowerCase();
        return a;
    }
}
