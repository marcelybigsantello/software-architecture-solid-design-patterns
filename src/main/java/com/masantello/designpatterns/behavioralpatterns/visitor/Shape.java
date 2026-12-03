package com.masantello.designpatterns.behavioralpatterns.visitor;

public interface Shape {

    void accept(ShapeVisitor visitor);
}
