package com.zll.p6;

import java.util.ArrayList;

public class ArrayListTest {
    static void main() {
        /*
        * 集合：长度可变的容器
        * 特点：长度可变，只能存储引用类型 (基本类型：byte, short, int, long, float, double, char, boolean)
        *      但是可以存储基本类型对应的包装类：Byte, Short, Integer, Long, Float, Double, Character, Boolean
        * 创建：ArrayList<泛型> 名称 = new ArrayList<>();
        * 方法：
        * 添加：add(元素)/add(索引, 元素)
        * 获取：get(索引)
        * 删除：remove(元素)/remove(索引)
        * 修改：set(索引, 元素)
        * 长度：size()
        * */

        ArrayList<String> list = new ArrayList<>();
        list.add("hello");
        list.add("aaaa");
        list.add(1, "bbbb");
        System.out.println(list);

        System.out.println(list.get(1));
        System.out.println(list.remove(1));
        System.out.println(list.remove("hello"));
        System.out.println(list);
        System.out.println(list.size());
    }
}
