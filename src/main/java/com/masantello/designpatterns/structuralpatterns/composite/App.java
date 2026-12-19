package com.masantello.designpatterns.structuralpatterns.composite;

public class App {

    public static void main(String[] args) {
        Shape circle = new Circle();
        Shape square = new Square();
        Shape triangle = new Triangle();

        // leaves = they are the end nodes, they do not have children
        circle.draw();
        square.draw();
        triangle.draw();

        System.out.println("======================================================================================== ");
        ShapeGroup shapeGroup = new ShapeGroup();
        shapeGroup.add(circle);
        shapeGroup.add(square);
        shapeGroup.add(triangle);
        shapeGroup.draw();

        System.out.println("======================================================================================== ");
        ShapeGroup anotherGroup = new ShapeGroup();
        anotherGroup.add(circle);
        anotherGroup.add(square);
        anotherGroup.add(triangle);
        anotherGroup.draw();

        //Composite Design Pattern is quite useful when dealing with User Interface Components
    }
}
