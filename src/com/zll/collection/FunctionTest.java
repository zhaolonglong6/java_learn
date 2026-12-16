package com.zll.collection;

import java.util.*;
import java.util.stream.Collectors;

public class FunctionTest {
    static void main() {
        /*
         * 方法引用（函数式接口才能用）：
         *   把已经存在的方法拿来用，当做函数式接口中的抽象方法的方法体
         *   :: 是方法引用的操作符
         *   注意：方法引用要有函数式接口；被引用的方法需存在，被引用方法的形参和返回值要和抽象方法保持一致；
         *         引用的方法需要满足当前的需求
         * 
         * 1.引用静态方法：类名::静态方法
         * 2.引用实例(成员)方法： 对象名::成员方法
         *                    本类：this::成员方法(静态方法没有this)
         *                    父类：super::成员方法静态方法没有super)
         * 3.引用构造方法：类名::new
         * 4.类名引用成员方法： 类名::成员方法
         *      限制：不能引用所有类的成员方法，如果抽象方法的第一个参数是A类型的，
         *      那么只能引用A类型的成员方法（用流处理的话一般是流里的每条数据的类型），
         *      如果抽象方法没有第二个参数，那么成员方法是无参的
         * 5.引用数组构造方法： 数据类型[]::new
         * */

        // 引用静态方法： 类名::静态方法
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "1", "2", "3", "4", "5");
        List<Integer> i = list.stream().map(Integer::parseInt).toList();
        System.out.println(i);

        System.out.println("------- 类名::new,数据类型[]::new -------");

        // 引用构造方法和数组构造方法
        // 把"张三,18", "李四,19", "王五,20",加入到Students中,并转成数组
        ArrayList<String> list2 = new ArrayList<>();
        Collections.addAll(list2, "张三,18", "李四,19", "王五,20");
        Students[] array = list2.stream()
                .map(Students::new)
                .toArray(Students[]::new);
        System.out.println(Arrays.toString(array));

        System.out.println("------- 类名::方法名,数据类型[]::new -------");

        //把array转成List
        List<Students> list3 = Arrays.stream(array).toList();
        //要求：从Students掏出名字的数组输出
        String[] names = list3.stream().map(Students::getName).toArray(String[]::new);
        System.out.println(Arrays.toString(names));

        System.out.println("------- 对象::方法名 -------");
        //list2，过滤到大于18岁的，并转成数组
        String[] filter = list2.stream().filter(new Students()::formatStr).toArray(String[]::new);
        System.out.println(Arrays.toString(filter));

    }
}

class Students {
    private String name;
    private int age;

    public Students() {
    }

    public Students(String str) {
        this.name = str.split(",")[0];
        this.age = Integer.parseInt(str.split(",")[1]);
    }

    public Students(String name, int age) {
        this.name = name;
        this.age = age;
    }

    //大于18岁的
    public boolean formatStr(String str){
        return Integer.parseInt(str.split(",")[1]) >18;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Students students = (Students) o;
        return age == students.age && Objects.equals(name, students.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }

    @Override
    public String toString() {
        return "Students{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
