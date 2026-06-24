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
 * Concepts Demonstrated:
 *   -> Sealed interfaces and permits clause
 *   -> Records as concise, immutable data carriers
 *   -> Non-sealed and final class extensions
 */
public sealed interface Shape permits Circle, Rectangle, Triangle {
	static String shapeType = "Polygon";
    double area();
    double perimeter();
    void display();
}

record Circle(double radius) implements Shape {
	final static String shapeType = "Circle";
    public double area() { return Math.PI * radius * radius; }
    public double perimeter() { return 2 * Math.PI * radius; }
    public String toString() {
        return "Circle [radius=" + radius +  "]";
    }
    public void display()
    {
    	System.out.println(shapeType+"=> Area: "+ area()+ ", Perimeter: "+ perimeter());
    }
}

record Triangle(double base, double height) implements Shape {
	final static String shapeType = "Triangle";
    public double area() { return 0.5 * base * height; }
    public double perimeter() { return base + height + Math.sqrt(base*base + height*height); }
    public String toString() {
        return "Triangle [base=" + base + ", height=" + height + "]";
    }
    public void display()
    {
    	System.out.println(shapeType+ "=> Area: "+ area()+ ", Perimeter: "+ perimeter());
    }
}

non-sealed class Rectangle implements Shape {
	final static String shapeType = "Rectangle";
    private final double length;
    private final double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }
    public double area() { return length * width; }
    public double perimeter() { return 2 * (length + width); }    
    public double getLength() { return length;}
	public double getWidth() { return width;}
	public String toString() {
        return "Rectangle [length=" + length + ", width=" + width + "]";
    }
    public void display()
    {
    	System.out.println(shapeType+ "=> Area: "+ area()+ ", Perimeter: "+ perimeter());
    }
}

final class Square extends Rectangle {
	final String shapeType = "Square";
    public Square(double side) {
        super(side, side);
    }

    @Override
    public String toString() {
        return "Square [side=" + super.getLength() + "]";
    }
    public void display()
    {
    	System.out.println(shapeType+ "=> Area: "+ area()+ ", Perimeter: "+ perimeter());
    }
}