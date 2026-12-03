package com.masantello.designpatterns.behavioralpatterns.visitor;

public interface ShapeVisitor {

    void visit(Circle circle);
    void visit(Rectangle rectangle);
}
