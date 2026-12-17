package com.masantello.designpatterns.structuralpatterns.adapter;

public class Subway implements Vehicle {

    @Override
    public void accelerate() {
        System.out.println("Subway is accelerating...");
    }
}
