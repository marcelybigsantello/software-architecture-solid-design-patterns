package com.masantello.designpatterns.structuralpatterns.decorator.exercise;

public class Onion extends SubwaySandwichDecorator {

    public Onion(SubwaySandwich subwaySandwich) {
        super(subwaySandwich);
    }

    @Override
    public float getCost() {
        return subwaySandwich.getCost() + 3;
    }

    @Override
    public String getDescription() {
        return subwaySandwich.getDescription() + "onion ";
    }
}
