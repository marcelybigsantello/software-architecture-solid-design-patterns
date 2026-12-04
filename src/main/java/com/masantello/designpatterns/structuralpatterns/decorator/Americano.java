package com.masantello.designpatterns.structuralpatterns.decorator;

public class Americano extends BeverageDecorator {

    public Americano(Beverage beverage) {
        super(beverage);
    }

    @Override
    public int getCost() {
        return this.beverage.getCost() + 4;
    }

    @Override
    public String getDescription() {
        return this.beverage.getDescription() + "americano ";
    }
}
