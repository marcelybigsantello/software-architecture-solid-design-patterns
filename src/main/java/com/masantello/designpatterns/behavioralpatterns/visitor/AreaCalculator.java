package com.masantello.designpatterns.behavioralpatterns.visitor;

public class AreaCalculator implements ShapeVisitor{

    @Override
    public void visit(Circle circle) {
        double area = Math.PI * circle.getRadius() * circle.getRadius();
        System.out.println("Total area of the circle: " + area);
    }

    @Override
    public void visit(Rectangle rectangle) {
        float area = rectangle.getHeight() * rectangle.getWidth();
        System.out.println("Total area of the rectangle: " + area);
    }
}
