package com.zll.p1;

public class Zhuanye extends Teacher{
    public Zhuanye() {
    }

    public Zhuanye(String name, int age, String subject) {
        super(name, age, subject);
    }

    @Override
    public void teach() {
        System.out.println("专业课教书...");
    }
}
