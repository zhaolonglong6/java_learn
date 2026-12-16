package com.zll.collection;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SetTest {
    public static void main(String[] args) {
        /*
        * Set接口：存储无序的、不重复的数据
        * 1.HashSet：无序、不重复、无索引
        * 2.LinkedHashSet：存取有序、不重复、无索引
        * 3.TreeSet：可排序、不重复、无索引
        * */

        Set<String> set = new HashSet<>();
        //新增，无序的，新增和读取顺序不同，新增的返回值为boolean，重复新增则返回false
        set.add("张三");
        set.add("李四");
        set.add("王五");
        boolean bool = set.add("张三");
        System.out.println(set);
        System.out.println(bool);

        //删除
        set.remove("张三");
        System.out.println(set);

        //是否包含
        System.out.println(set.contains("王五"));

        //集合长度
        System.out.println(set.size());

        //清空
        //set.clear();

        //是否为空
        System.out.println(set.isEmpty());

        /*
        * 遍历方式：lambda表达式、增强for循环、Iterator迭代器
        * */
        set.forEach(s -> System.out.println(s));

        for (String s : set) {
            System.out.println(s);
        }

        Iterator<String> iterator = set.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }

}
