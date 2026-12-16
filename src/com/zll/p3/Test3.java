package com.zll.p3;

public class Test3 {
    static void main() {
        Rect rect = new Rect(10, 20);
        Circle circle = new Circle(5);

        Students s = new Students("Zhangsan", 20);
        s.printInfo(rect);
        s.printInfo(circle);

    }
}
