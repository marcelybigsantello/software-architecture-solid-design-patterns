package com.masantello.designpatterns.structuralpatterns.decorator.exercise;

public class Tomato extends SubwaySandwichDecorator {

    public Tomato(SubwaySandwich subwaySandwich) {
        super(subwaySandwich);
    }

    @Override
    public float getCost() {
        return subwaySandwich.getCost() + 3.5f;
    }

    @Override
    public String getDescription() {
        return subwaySandwich.getDescription() + "tomato ";
    }

}
