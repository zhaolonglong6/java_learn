package com.zll.p1;

public class Test1 {
    static void main() {
        Benke b = new Benke("Zhangsan", 20, "一年级");
        b.study();
        b.sleep();
        b.eat();
        System.out.println(b.getName() + " " + b.getAge() + " " + b.getGrade());

        System.out.println("-------");

        Yanjiusheng y = new Yanjiusheng("Lisi", 25, "硕士");
        y.study();
        y.sleep();
        y.eat();
        System.out.println(y.getName() + " " + y.getAge() + " " + y.getGrade());

        System.out.println("-------");
        Tongshi t = new Tongshi("Wangwu", 30, "通识课");
        t.teach();
        t.sleep();
        t.eat();
        System.out.println(t.getName() + " " + t.getAge() + " " + t.getSubject());

        System.out.println("-------");

        Zhuanye z = new Zhuanye("Zhaoliu", 35, "专业课");
        z.teach();
        z.sleep();
        z.eat();
        System.out.println(z.getName() + " " + z.getAge() + " " + z.getSubject());
    }
}
