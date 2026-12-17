package com.masantello.designpatterns.structuralpatterns.bridge;

// Abstraction
public abstract class Shape {

    protected Renderer renderer;

    public Shape(Renderer renderer) {
        this.renderer = renderer;
    }

    abstract void draw();
}
