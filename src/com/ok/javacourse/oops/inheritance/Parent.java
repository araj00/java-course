package com.ok.javacourse.oops.inheritance;

public class Parent extends GrandParent{
    public Parent(){
        super();
        System.out.println("Parent method called");
        System.out.println("calling from parent " + super.isHasSuperPowers());
    }

    @Override
    public void numberOfLanguagesCanSpeak(){
        System.out.println("Number of languages can speak:- " + 1);
    }
}
