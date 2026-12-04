package com.masantello.designpatterns.structuralpatterns.decorator.exercise;

public class Cheese extends SubwaySandwichDecorator {

    public Cheese(SubwaySandwich subwaySandwich) {
        super(subwaySandwich);
    }

    @Override
    public float getCost() {
        return this.subwaySandwich.getCost() + 3.5f;
    }

    @Override
    public String getDescription() {
        return this.subwaySandwich.getDescription() + "cheese ";
    }

}
