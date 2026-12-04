package com.masantello.designpatterns.structuralpatterns.decorator.exercise;

public class Salad extends SubwaySandwichDecorator {

    public Salad(SubwaySandwich subwaySandwich) {
        super(subwaySandwich);
    }

    @Override
    public float getCost() {
        return this.subwaySandwich.getCost() + 3;
    }

    @Override
    public String getDescription() {
        return this.subwaySandwich.getDescription() + "salad ";
    }

}
