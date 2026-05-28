package com.ok.javacourse.oops.inner_classes;

public class Main {
    public static void main(String[] args) {
//      These are the examples of static nested class and member inner class
//
//        Car car = new Car("Tata", "creta");
//
//        Car.Engine engine = car.new Engine();
//
//        engine.startEngine();
//        engine.stopEngine();
//
//        Car.Tyre tyre1 = new Car.Tyre("tyre A");
//        tyre1.displayInfo();
//        Car.Tyre tyre2 = new Car.Tyre("tyre B");
//        tyre2.displayInfo();
//        tyre1.displayInfo();

        ShoppingCart cart = new ShoppingCart(125);
//      example of anonymous inner class
        cart.doPayment(new Payment() {
            @Override
            public void pay(double totalAmount) {
                System.out.println("Payment of " + totalAmount + " done using creditcard");
            }
        });
// example of local inner class
        Hotel hotel = new Hotel("Jasmine Hotel", 10, 5);
        hotel.bookingRooms("Jasmine Hotel", "Mahesh", 5);
        hotel.bookingRooms("Jasmine Hotel", "Rakesh", 5);

    }
}
