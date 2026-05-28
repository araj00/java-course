package com.ok.javacourse.enums;

public enum Day {
  Sunday("Sanivar"),
  Monday("Somvar"),
  Tuesday("Mangalvar"),
  Wednesday("Budhvar"),
  Thursday("Guruvar"),
  Friday("Shukravar"),
  Saturday("Sanivar");


    private final String hindi;

    Day(String hindi){
        this.hindi = hindi;
    }

    public String getHindi() {
        return this.hindi;
    }

    public void display(){
      System.out.println("Today is "+ this.name());
    }
}
