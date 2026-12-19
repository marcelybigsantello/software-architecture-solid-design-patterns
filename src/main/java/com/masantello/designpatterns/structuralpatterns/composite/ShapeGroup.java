package com.masantello.designpatterns.structuralpatterns.composite;

import java.util.ArrayList;
import java.util.List;

// Composite
public class ShapeGroup implements Shape {

    private final List<Shape> shapesList = new ArrayList<>();

    public void add(Shape shape) {
        this.shapesList.add(shape);
    }

    public void remove(Shape shape) {
        this.shapesList.remove(shape);
    }

    @Override
    public void draw() {
        System.out.println("Drawing a Group of Shapes: ");
        for (Shape shape : shapesList) {
            shape.draw();
        }
    }
}
