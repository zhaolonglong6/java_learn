package com.zll.p1;

public class Tongshi extends Teacher{
    public Tongshi() {
    }

    public Tongshi(String name, int age, String subject) {
        super(name, age, subject);
    }

    @Override
    public void teach() {
        System.out.println("通识课教书...");
    }
}
