package com.ok.javacourse.generic_examples;

enum OPERATION{
    ADD, MULTIPLY, DIVIDE, SUBTRACT;

    public <T extends Number> double apply(T a, T b){
        return switch (this){
            case ADD -> a.doubleValue() + b.doubleValue();
            case MULTIPLY -> a.doubleValue() * b.doubleValue();
            case DIVIDE -> a.doubleValue() / b.doubleValue();
            case SUBTRACT -> a.doubleValue() - b.doubleValue();
            default -> throw new AssertionError("operation error: " + this);
        };
    }
}

public class Test {
    public static void main(String[] args) {
     MyNumber number = new MyNumber(12);
     Boxx<MyNumber> boxx = new Boxx<>(number);
     MyNumber value = boxx.getItem();
     value.print();
     OPERATION opr = OPERATION.DIVIDE;
     System.out.println(opr.apply(1,4));
    }
}

interface Printable{
    void print();
}

class MyNumber extends Number implements Printable{

    private final Integer a;

    public MyNumber(Integer a){
        this.a = a;
    }

    @Override
    public double doubleValue() {
        return a;
    }

    @Override
    public float floatValue() {
        return a;
    }

    @Override
    public long longValue() {
        return a;
    }

    @Override
    public int intValue() {
        return a;
    }

    @Override
    public void print() {
        System.out.println("Value is " + a);
    }
}

// in bounded generic class (which means conditional generic) we must use class with '&' and then interface. Not following this order will result into the error.
class Boxx<T extends Number & Printable>{
    private T item;

   public Boxx(T item){
       this.item = item;
   }

    public T getItem() {
        return item;
    }

    public void setItem(T item) {
        this.item = item;
    }
}
