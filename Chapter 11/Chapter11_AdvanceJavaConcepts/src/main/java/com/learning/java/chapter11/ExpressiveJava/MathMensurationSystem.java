package com.learning.java.chapter11.ExpressiveJava;
/**
 * Chapter 11: Advanced Java Concepts - Project Amber
 * 
 * Author: Gaurav Agarwal
 * Version: 1.1
 * 
 * Description:
 * This example models a small geometry system with different shape types.
 * It shows how sealed classes can restrict inheritance, records can define
 * immutable data holders, and non-sealed/final classes can selectively extend behavior.
 *
 * Concepts Demonstrated: MathMensurationSystem
 *   -> Sealed interfaces and permits clause
 *   -> Records as concise, immutable data carriers
 *   -> Non-sealed and final class extensions
 */
public class MathMensurationSystem {
    public static void main(String[] args) {
        Shape circle = new Circle(5);
        Shape triangle = new Triangle(3, 4);
        Shape rectangle = new Rectangle(4, 6);
        Shape square = new Square(4);

        System.out.println("---- Different Geometry Shape dimensions ----");
        System.out.println(circle);
        System.out.println(triangle);
        System.out.println(rectangle);
        System.out.println(square);
        System.out.println("------------------------------------------------");

        
		
		 circle.display();
		 triangle.display();
		 rectangle.display();
		 square.display();
        
        
		/*
		 * printShapeInfo(circle); printShapeInfo(triangle); printShapeInfo(rectangle);
		 * printShapeInfo(square);
		 */
    }

    private static void printShapeInfo(Shape shape) {
        System.out.print("Shape Type: ");
        if (shape instanceof Circle c)
            System.out.printf("Circle with radius %.2f, Area: %.2f%n", c.radius(), c.area());
        else if (shape instanceof Triangle t)
            System.out.printf("Triangle with base %.2f & height %.2f, Area: %.2f%n", t.base(), t.height(), t.area());
        else if (shape instanceof Rectangle r)
            System.out.printf("Rectangle with Area: %.2f%n", r.area());
    }
}
