package com.zll.p3;

public class Circle extends Shape {
    private double radius;
    private final double PI = 3.14;

    public Circle() {
    }

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public void getPerimeter() {
        System.out.println("圆的周长为：" + 2 * PI * radius);
    }
    @Override
    public void getArea() {
        System.out.println("圆的面积为：" + PI * radius * radius);
    }
}
