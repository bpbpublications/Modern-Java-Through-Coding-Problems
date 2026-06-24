package com.learning.java.chapter11.ExpressiveJava;

/**
 * Chapter 11: Advanced Java Concepts - Project Amber
 * 
 * Author: Gaurav Agarwal
 * Version: 1.2
 * 
 * Description:
 * Enhanced Geometry System to demonstrate Pattern Matching in Java 17.
 * Builds upon the sealed Shape hierarchy introduced earlier.
 * 
 * Concepts Demonstrated:
 *  - Pattern Matching for instanceof (guarded logic, null safety)
 *  - Exhaustive type handling in sealed hierarchies
 */

public class GeometryPatternMatching {

    public static void main(String[] args) {
        Shape circle = new Circle(5);
        Shape largeCircle = new Circle(15);
        Shape rectangle = new Rectangle(4, 6);
        Shape triangle = new Triangle(3, 4);
        Shape square = new Square(10);
        Shape unknown = null;

        System.out.println("---- Shape Analysis (Pattern Matching for instanceof) ----");
        analyzeShapeInstanceof(circle);
        analyzeShapeInstanceof(largeCircle);
        analyzeShapeInstanceof(rectangle);
        analyzeShapeInstanceof(triangle);
        analyzeShapeInstanceof(square);
        analyzeShapeInstanceof(unknown);
    }

    // ----------------------------------------
    // Pattern Matching for instanceof
    // ----------------------------------------
    private static void analyzeShapeInstanceof(Shape shape) {
        if (shape == null) {
            System.out.println("Shape is null – cannot analyze.");
            return;
        }

        if (shape instanceof Circle c && c.radius() > 10) {
            System.out.println("Large Circle detected with radius: " + c.radius() + ", Area: " + c.area());
        } else if (shape instanceof Circle c) {
            System.out.println("Regular Circle with radius: " + c.radius() + ", Area: " + c.area());
        } else if (shape instanceof Square s) {
            System.out.println("Square detected with side: " + s.getLength()  + ", Area: " + s.area() + ", Perimeter: " + s.perimeter());                              
        } else if (shape instanceof Rectangle r) {
            System.out.println("Rectangle of length " + r.getLength() + " and width " + r.getWidth() + ", Area: " + r.area());
        } else if (shape instanceof Triangle t && t.base() == t.height()) {
            System.out.println("Isosceles Triangle with base=height=" + t.base() + ", Area: " + t.area());
        } else if (shape instanceof Triangle t) {
            System.out.println("Regular Triangle with base " + t.base() + " & height " + t.height() + ", Area: " + t.area());
        } else {
            System.out.println("Unknown shape type.");
        }
    }
}
