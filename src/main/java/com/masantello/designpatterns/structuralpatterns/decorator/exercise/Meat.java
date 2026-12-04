package com.masantello.designpatterns.structuralpatterns.decorator.exercise;

public class Meat extends SubwaySandwichDecorator {

    public Meat(SubwaySandwich subwaySandwich) {
        super(subwaySandwich);
    }

    @Override
    public float getCost() {
        return subwaySandwich.getCost() + 7.5f;
    }

    @Override
    public String getDescription() {
        return subwaySandwich.getDescription() + "meat ";
    }

}
