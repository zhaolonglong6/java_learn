package com.zll.p2;

public class Chef extends Staff {
    public Chef() {
    }

    public Chef(String name, int no, String salary) {
        super(name, no, salary);
    }

    @Override
    public void doWork() {
        System.out.println("炒菜...");
    }
}
