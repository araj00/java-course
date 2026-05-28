package com.ok.javacourse.enums;

public class Main {
    public static void main(String[] args) {
//    while defining enum it is necessary to first initiate enums then any other variable and methods
//    enum by default is Static so we don't need to explicitly declare it
//    in enum we can define other methods and custom constructor also.
       Day day = Day.Monday;
       System.out.println(day.ordinal() + " " + day);
       System.out.println(Day.valueOf("Friday").ordinal());
       day.display();

       Day[] listOfDays = Day.values();
       for(Day i: listOfDays){
           System.out.println(i);
       }
//    the below switch method is being used as expression which will return some value therefore it is required to use default otherwise it will throw error
       String result = switch (day){
           case Monday -> "M";
           case Tuesday -> "T";
           default -> "Weekend";
       };

       System.out.println(result);
    }
}
