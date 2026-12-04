package com.masantello.designpatterns.structuralpatterns.decorator.exercise;

public class SubwaySandwichDecorator implements SubwaySandwich {

    protected SubwaySandwich subwaySandwich;

    public SubwaySandwichDecorator(SubwaySandwich subwaySandwich) {
        this.subwaySandwich = subwaySandwich;
    }

    @Override
    public float getCost() {
        return this.subwaySandwich.getCost();
    }

    @Override
    public String getDescription() {
        return this.subwaySandwich.getDescription();
    }
}
