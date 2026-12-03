package com.masantello.designpatterns.behavioralpatterns.visitor;

import java.util.ArrayList;
import java.util.List;

public class App {

    public static void main(String[] args) {
        List<Shape> shapes = new ArrayList<>();
        shapes.add(new Circle(16));
        shapes.add(new Rectangle(5, 2));

        ShapeDrawer shapeDrawer = new ShapeDrawer();

        for (Shape s : shapes) {
            s.accept(shapeDrawer);
        }

        System.out.println("=========================================================================================");
        var areaCalculator = new AreaCalculator();
        for (Shape shape : shapes) {
            shape.accept(areaCalculator);
        }
    }
}
