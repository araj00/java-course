package com.ok.javacourse.oops.interfaces;

public class Main {
    public static void main(String[] args) {
//    interface helps to achieve two things:- 1. Multiple Inheritance     2. Abstraction.
//    interface is the blueprint of the class which consists of abstract methods, static constants and methods and default methods.
//    since interface already consists of abstract methods, default and static constants and methods then using keywords like static, public will be redundant.
//    not using public and abstract gives no error as they are already redundant.


        Dog dog = new Dog();
        Cat cat = new Cat();

//      If I call Dog.Max_Age and Animal.Max_Age then will those throw errors.
        System.out.println(Dog.Max_Age);
        System.out.println(Animal.Max_Age);
//      Ans:- No, it is because those are static constants.

        dog.eat();
        dog.sleep();

        cat.eat();
        cat.sleep();
//      default method helps you to avoid writing override methods in subclasses if they have same business logic and can be written in interfaces only unlike abstract methods which further need to be override into subclasses

        cat.information();
//      What is the difference between interfaces and abstract class?
//      interface helps you in achieving multiple inheritance effectively. It consists of abstract , static methods and no constructor as it can not be used in initiating the objects
//      abstract class consists of constructors due to which it has instance variables for initiating objects  , abstract and concrete methods both.
    }
}
