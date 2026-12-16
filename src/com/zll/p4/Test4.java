package com.zll.p4;

public class Test4 {
    static void main() {
        Dog dog = new Dog(2, "white");
        Cat cat = new Cat(1, "black");

        Person person = new Person("Zhangsan", 20);
        person.keepPet(dog, "火腿肠");
        System.out.println("-------------");
        person.keepPet(cat, "鱼");

    }
}
