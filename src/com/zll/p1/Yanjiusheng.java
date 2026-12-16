package com.zll.p1;

public class Yanjiusheng extends Student{
    public Yanjiusheng() {
    }

    public Yanjiusheng(String name, int age, String grade) {
        super(name, age, grade);
    }

    @Override
    public void study() {
        System.out.println("研究生阶段的学习...");
    }

    @Override
    public void sleep() {
        System.out.println("研究生升级豪华宿舍...");
    }
}
