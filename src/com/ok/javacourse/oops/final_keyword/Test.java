package com.ok.javacourse.oops.final_keyword;

public class Test {
    public static void main(String[] args) {
//        final means a constant variable, methods or class.
//        by declaring final on a variable mean you cannot reassign the variable with another value;
//        same for methods , final methods can not be overriden. To see that go to Car and make a method final and then do extend Car class in EVCar and try to override that method it will give error.
//        same for class , final class does not allow to use it in extending with other subclass. To see that use the Car as final class and make it the parent class of EvCar, will get error there.
         EVCar ev1 = new EVCar();
         EVCar ev2 = new EVCar();

         ev1.getAirBags();
         ev2.getAirBags();
    }
}
