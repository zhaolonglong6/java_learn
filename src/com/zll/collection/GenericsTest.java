package com.zll.collection;

import java.util.ArrayList;
import java.util.List;

public class GenericsTest {
    public static void main(String[] args) {
        /*
        * 泛型：如果在定义类、接口、方法时，类型不确定时，就可以定义泛型类、泛型接口、泛型方法
        * 1. 泛型类：在类名后面添加<类型参数>
        * 2. 泛型接口：在接口名后面添加<类型参数>
        * 3. 泛型方法：在方法返回类型前面添加<类型参数>
        * 如果类型不确定，但知道属于某个继承体系，那么就可以使用通配符<?>，通配符主要用于限定范围
        * 1.? extends E：表示类型参数是E类型或其子类型
        * 2.? super E：表示类型参数是E类型或其父类型
        * */

        //泛型方法测试
        List<Ye> list = new ArrayList<>();
        List<Fu> list2 = new ArrayList<>();
        List<Zi> list3 = new ArrayList<>();
        List<Student> list4 = new ArrayList<>();
        printArray(list);
        printArray(list2);
        printArray(list3);
        //printArray(list4);

    }

    //泛型方法
    public static void printArray(List<? extends Ye> a) {
        System.out.println(a);
    }
}

class Ye {
    @Override
    public String toString() {
        return "Ye{}";
    }
}
class Fu extends Ye{
    @Override
    public String toString() {
        return "Fu{}";
    }
}
class Zi extends Fu{
    @Override
    public String toString() {
        return "Zi{}";
    }
}

//泛型类
class Student<T> {
    public void add(T t){
        System.out.println(t);
    }
    @Override
    public String toString() {
        return "Student{}";
    }
}

//泛型接口
interface Util<T> {
    void add(T t);
}

//实现泛型接口可以直接指定类型，也可以延续泛型
class MyUtil implements Util<String> {
    @Override
    public void add(String s) {

    }
}
class MyUtil2<T> implements Util<T> {
    @Override
    public void add(T t) {

    }
}




