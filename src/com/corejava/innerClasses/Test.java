package com.corejava.innerClasses;

public class Test{

    public static void main(String[] args) {
//        Car car = new Car("Tata Safari");
//        Car.Enginne enginne = car.new Enginne();
//        enginne.start();;
//        enginne.start();
//        Computer computer = new Computer("HP", "ACS", "AAA");
//        computer.getOs().displayInfo();
//

//        ShoppingCart shoppingCart = new ShoppingCart(150);
//        CreditCard creditCard = new CreditCard("12345");
//        shoppingCart.processPayment(creditCard);


        Hotel hotel = new Hotel("Sushine Hotel", 10, 5);
        hotel.setReservedRoom("ankit", 1);
        hotel.setReservedRoom("sunil", 6);
    }
}
