package com.ok.javacourse.oops.polymorphism;

public class Test {
    public static void main(String[] args){
//      There are two types of polymorphism:- Compile time polymorphism and Runtime polymorphism
//      Compile time polymorphism is also known as overloading in which methods are with same name but different parameters
//      Runtime polymorphism is also known as dynamic method dispatch or overriding in which methods inherited from parent are changed with different logic

//      This is the way of using polymorphism where you give instance the reference of the parent class but assign it with subclass.
        Animal dog1 = new Dog();

        dog1.sayHello();
//      Now, suppose if there is another method in Dog class but not in Animal then will those methods can be called using instances of any dog class in polymorphism.

//        dog1.sayBye();  ---> this will throw an error as in polymorphism you can call only those methods defined in parent class and not in child class
    }

}
