package com.corejava.innerClasses;

public class Hotel {
    private String name;
    private int totalRoom;
    private int reservedRoom;

    public Hotel(String name, int totalRoom, int reservedRoom) {
        this.name = name;
        this.totalRoom = totalRoom;
        this.reservedRoom = reservedRoom;
    }
    public void setReservedRoom(String guestName, int numOfRooms) {
      class ReservationValidator{
          boolean validate(){
              if(guestName == null || guestName.isBlank()) {
                  System.out.println("Guest name can not be empty !");
                  return false;
              }
              if(numOfRooms < 0) {
                  System.out.println("Numbers of rooms should be positive");
                  return false;
              }
              if(reservedRoom + numOfRooms > totalRoom) {
                  System.out.println("Not enough rooms available.");
                  return false;
              }
              return true;
          }
      }
      ReservationValidator validator = new ReservationValidator();

      if(validator.validate()){
          reservedRoom += numOfRooms;
          System.out.println("Reservation confirmed for " + guestName + " for " + numOfRooms);
      }else {
          System.out.println("Reservation failed");
      }
    }
}
