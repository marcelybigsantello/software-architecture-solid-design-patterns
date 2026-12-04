package com.masantello.designpatterns.structuralpatterns.decorator.exercise;

public class App {

    public static void main(String[] args) {
        SubwaySandwich subwaySandwich = new Sauce(new Meat(new Tomato(new Salad(new Cheese(new Bread(
                new PlainSubwaySandwich()))))));
        System.out.println(subwaySandwich.getCost());
        System.out.println(subwaySandwich.getDescription());
    }
}
