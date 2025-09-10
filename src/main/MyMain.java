package main;

import packageA.Circle;

import packageB.Triangle;

public class MyMain {
    public static void main(String[] args) {
        Circle circle = new Circle(5);
        double calculateArea = circle.calculateArea();
        System.out.println("calculateArea = " + calculateArea);

        Circle circle1 = new Circle();
        circle1.setRadius(12);
        double calculateArea1 = circle1.calculateArea();
        System.out.println("calculateArea1 = " + calculateArea1);

        Triangle triangle = new Triangle(10,20);
        double calculateArea2 = triangle.calculateArea();
        System.out.println("calculateArea2 = " + calculateArea2);
    }
}
