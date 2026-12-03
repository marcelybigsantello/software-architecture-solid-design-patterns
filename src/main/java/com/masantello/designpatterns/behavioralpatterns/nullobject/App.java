package com.masantello.designpatterns.behavioralpatterns.nullobject;

public class App {

    public static void main(String[] args) {
        CustomerFactory factory = new CustomerFactory();
        System.out.println(factory.getCustomer("Scarlet").get());
        System.out.println(factory.getCustomer("Joe").get());

    }
}
