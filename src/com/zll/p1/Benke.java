package com.zll.p1;

public class Benke extends Student{
    public Benke() {
    }

    public Benke(String name, int age, String grade) {
        super(name, age, grade);
    }

    @Override
    public void study() {
        System.out.println("本科阶段的学习...");
    }
}
