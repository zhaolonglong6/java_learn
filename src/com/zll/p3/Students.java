package com.zll.p3;

public class Students {
    private String name;
    private int age;

    public Students() {
    }

    public Students(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void printInfo(Shape shape){
        shape.getPerimeter();
        shape.getArea();
    }
}
