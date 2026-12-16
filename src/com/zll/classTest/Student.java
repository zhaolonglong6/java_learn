package com.zll.classTest;

public class Student {
    // static 静态变量，用于共享数据
    static String teacher = "Mr. Smith";
    String name;
    int age;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public static String getTeacher() {
        return teacher;
    }

    public static void setTeacher(String teacher) {
        Student.teacher = teacher;
    }
}
