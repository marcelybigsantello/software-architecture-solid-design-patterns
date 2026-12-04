package com.masantello.designpatterns.structuralpatterns.decorator;

public class App {

    public static void main(String[] args) {
        Beverage beverage = new Americano(new Cappuccino(new Sugar(new Sugar(new Milk(new PlainBeverage())))));
        System.out.println(beverage.getCost());
        System.out.println(beverage.getDescription());
    }
}
