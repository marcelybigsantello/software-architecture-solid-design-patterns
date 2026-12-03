package com.masantello.designpatterns.behavioralpatterns.visitor;

public class Rectangle implements Shape {

    private float width;
    private float height;

    public Rectangle(float width, float height) {

        this.width = width;
        this.height = height;
    }

    public float getWidth() {
        return width;
    }

    public float getHeight() {
        return height;
    }

    @Override
    public void accept(ShapeVisitor visitor) {

        visitor.visit(this);
    }
}
