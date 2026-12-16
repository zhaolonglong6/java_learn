package com.zll.p5;

public interface Animal {
    public static final String Name = "Animal";
    public abstract void eat();
    public default void sleep() {
        System.out.println(" sleeping ");
    }
    public static void run() {
        System.out.println(" running ");
    }
}
