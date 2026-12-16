package com.zll.p4;

public class Cat extends Animal{
    public Cat() {
    }

    public Cat(int age, String color) {
        super(age, color);
    }

    @Override
    public void eat(String food) {
        //得到父类的变量
        System.out.println(getColor() + "猫吃的是" + food);
    }

    public void catchMouse() {
        System.out.println("抓老鼠");
    }
}
