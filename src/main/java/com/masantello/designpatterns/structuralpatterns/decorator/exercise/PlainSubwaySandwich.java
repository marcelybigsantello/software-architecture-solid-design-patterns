package com.masantello.designpatterns.structuralpatterns.decorator.exercise;

public class PlainSubwaySandwich implements SubwaySandwich {

    @Override
    public float getCost() {
        return 0;
    }

    @Override
    public String getDescription() {
        return "";
    }
}
