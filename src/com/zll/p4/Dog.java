package com.zll.p4;

public class Dog extends Animal{
    public Dog() {
    }

    public Dog(int age, String color) {
        super(age, color);
    }

    @Override
    public void eat(String food) {
        System.out.println(getAge() + "岁的" + getColor() + "的狗吃的是" + food);
    }

    public void lookHome() {
        System.out.println("看家");
    }
}
