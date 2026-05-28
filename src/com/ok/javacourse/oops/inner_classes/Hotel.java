package com.ok.javacourse.oops.inner_classes;

public class Hotel {
    private String name;
    private int totalRooms;
    private int reservedRooms;

    public Hotel(String name, int totalRooms, int reservedRooms) {
        this.name = name;
        this.totalRooms = totalRooms;
        this.reservedRooms = reservedRooms;
    }

    public void bookingRooms(String name, String guestName, int numberOfBookings){
        class BookingValidator{
            private boolean isValidate;

            private boolean doValidation(){
                if(name.isBlank() || !name.equals(Hotel.this.name)){
                    System.out.println("Hotel name is not assigned properly");
                    return false;
                }
                if(numberOfBookings < 0){
                    System.out.println("count of bookings is not assigned properly");
                    return false;
                }
                if(totalRooms - reservedRooms < numberOfBookings){
                    System.out.println("no rooms are available");
                    return false;
                }
                if(guestName.isBlank()){
                    System.out.println("Guest name can not be empty");
                    return false;
                }
                return true;
            }
        } 

        BookingValidator validator = new BookingValidator();
        if(validator.doValidation()){
            reservedRooms += numberOfBookings;
            System.out.println(numberOfBookings + " rooms in " + name +" hotel is booked successfully for " + guestName);
        }
    }
}
