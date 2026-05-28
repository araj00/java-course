package com.ok.javacourse.oops.inheritance;

public class GrandParent {
    private String name;
    private int age;

    private boolean hasSuperPowers;

    public GrandParent(){
        hasSuperPowers = true;
        System.out.println("Grand Parent method called");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public boolean isHasSuperPowers() {
        return hasSuperPowers;
    }

    public void setHasSuperPowers(boolean hasSuperPowers) {
        this.hasSuperPowers = hasSuperPowers;
    }

    public void numberOfLanguagesCanSpeak(){
        System.out.println("No. of languages can speak:- " + 2);
    }
}
