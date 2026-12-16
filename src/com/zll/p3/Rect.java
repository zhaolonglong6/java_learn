package com.zll.p3;

public class Rect extends Shape {
    private double length;
    private double width;

    public Rect() {
    }

    public Rect(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    @Override
    public void getPerimeter() {
        System.out.println("矩形的周长为：" + 2 * (length + width));
    }
    @Override
    public void getArea() {
        System.out.println("矩形的面积为：" + length * width);
    }
}
