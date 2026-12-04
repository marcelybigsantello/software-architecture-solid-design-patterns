package com.masantello.designpatterns.structuralpatterns.decorator.exercise;

public class Sauce extends SubwaySandwichDecorator {

    public Sauce(SubwaySandwich subwaySandwich) {
        super(subwaySandwich);
    }

    @Override
    public float getCost() {
        return subwaySandwich.getCost() + 2.5f;
    }

    @Override
    public String getDescription() {
        return subwaySandwich.getDescription() + "sauce ";
    }
}
