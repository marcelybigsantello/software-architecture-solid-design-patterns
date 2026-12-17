package com.masantello.designpatterns.structuralpatterns.bridge;

public class Circle extends Shape {

    public Circle(Renderer renderer) {
        super(renderer);
    }

    @Override
    void draw() {
        this.renderer.render("CIRCLE");
    }
}
