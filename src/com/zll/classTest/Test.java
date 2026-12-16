package com.zll.classTest;

public class Test {
    /*
    * 内存分析
    * 方法区、堆、栈
    * 方法区：存的是class字节码文件，用到了就存进去，存储类的结构信息，如方法、字段、常量等
    * 堆内存：有new的都在，还有static也会进堆
    * 栈内存：方法调用进栈，方法调用完毕出栈
    * 变量：指向堆数据的内存地址
    * this：指向当前对象的内存地址
    * static：共享的，用类访问的，对于方法（静态只能调用静态，非静态两者都行，静态方法没有this）
    * final：声明常量，常量大写，不可修改（基本数据类型和引用类型有所不同）
    * private：私有的，只能在当前类访问，不能被子类继承
    * */

    static void main() {
        Student s = new Student();

        Student.teacher = "Mrs. Jones";
        s.name = "Zhang San";
        s.age = 18;
        //s.teacher = "Mr. Smith";
        //静态区的变量地址也会存在对象中，所以s.teacher也能使用
        System.out.println(s.name + " " + s.age + " " + Student.teacher);
        System.out.println(s.age++);
        System.out.println(s.age);
    }
}
