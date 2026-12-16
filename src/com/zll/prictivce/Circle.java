package com.zll.prictivce;

public class Circle {
    //private写了就必须用set、get了
    private int r;
    private final double PI = 3.14;

    public Circle() {
    }

    public Circle(int r) {
        this.r = r;
    }

    public int getR() {
        return r;
    }

    public void setR(int r) {
        this.r = r;
    }

    public double getPI() {
        return PI;
    }

    // 获取圆的面积
    public double getArea() {
        return PI * r * r;
    }

    // 获取圆的周长
    public double getCircumference() {
        return 2 * PI * r;
    }

}
