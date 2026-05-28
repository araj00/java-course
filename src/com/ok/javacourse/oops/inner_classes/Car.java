package com.ok.javacourse.oops.inner_classes;

public class Car {

    private String name;

    private String model;

    private boolean isEngineOn;

    public Car(String name, String model){
        this.name = name;
        this.model = model;
    }
// example of inner class member
    class Engine{
        public void startEngine(){
            if(!isEngineOn){
                isEngineOn = true;
            }
            System.out.println(name + " " + model + " engine started");
        }

        public void stopEngine(){
            if(isEngineOn){
                isEngineOn = false;
            }
            System.out.println(name + " " + model + " engine stopped");
        }
    }
//   example of static nested class
     static class Tyre{
        private String type;

    public Tyre(String type) {
        this.type = type;
    }

    public void displayInfo(){
        System.out.println("USB type " + type);
    }
}

}
