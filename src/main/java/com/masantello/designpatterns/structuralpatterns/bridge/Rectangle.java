package com.masantello.designpatterns.structuralpatterns.bridge;

public class Rectangle extends Shape {

    public Rectangle(Renderer renderer) {
        super(renderer);
    }

    @Override
    void draw() {
        this.renderer.render("RECTANGLE");
    }
}
