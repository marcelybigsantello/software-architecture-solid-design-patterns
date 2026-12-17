package com.masantello.designpatterns.structuralpatterns.bridge;

// Concrete Implementors
public class VectorRenderer implements Renderer {

    @Override
    public void render(String shape) {
        System.out.println("Vector rendering: " + shape);
    }
}
