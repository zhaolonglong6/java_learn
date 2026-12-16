package com.zll.p5;

public class Test5 {
    //匿名内部类与interface
    static void main() {
        Dog d = new Dog();
        d.eat();
        d.sleep();
        Animal.run();

        test();
    }

    static void test(){
        System.out.println("你好");
        Animal an = new Animal() {
            @Override
            public void eat() {
                System.out.println("吃一顿大的匿名内部类");
            }

            @Override
            public void sleep() {
                System.out.println("睡一顿大的匿名内部类");
            }
        };
        an.eat();
        an.sleep();
    }
}
