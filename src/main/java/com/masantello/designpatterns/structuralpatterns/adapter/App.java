package com.masantello.designpatterns.structuralpatterns.adapter;

public class App {

    public static void main(String[] args) {
        Vehicle bus = new Bus();
        Vehicle car = new Car();
        Vehicle subway = new Subway();
        Vehicle bicycle = new BicycleAdapter(new Bicycle());

        bus.accelerate();
        car.accelerate();
        subway.accelerate();
        bicycle.accelerate();

    }
}
