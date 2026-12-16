package com.zll.p2;

public class Test2 {
    static void main() {
        Manager m = new Manager("Zhangsan", 1001, "5000", "M001");
        m.doWork();
        m.eat();
        System.out.println(m.getName()+ " " + m.getNo() + " " + m.getSalary() + " " + m.getManageNum());

        System.out.println("------");

        Chef c = new Chef("Lisi", 1002, "4000");
        c.doWork();
        c.eat();
        System.out.println(c.getName()+ " " + c.getNo() + " " + c.getSalary());
    }
}
