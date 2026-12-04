package com.masantello.designpatterns.structuralpatterns.decorator.exercise;

public class Bread extends SubwaySandwichDecorator {

    public Bread(SubwaySandwich subwaySandwich) {
        super(subwaySandwich);
    }

    @Override
    public float getCost() {
        return this.subwaySandwich.getCost() + 5;
    }

    @Override
    public String getDescription() {
        return this.subwaySandwich.getDescription() + "bread ";
    }

}
