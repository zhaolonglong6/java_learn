package com.zll.collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ListTest {
    static void main() {
        /*
        * List接口，有序集合，可以重复，有索引, 是Collection接口的子接口
        * 除继承的方法外，还新增了以下方法：
        * get(int index): 返回指定索引处的元素
        * set(int index, E element): 替换指定索引处的元素
        * add(int index, E element): 在指定索引处插入元素
        * remove(int index): 删除指定索引处的元素
        *
        * 遍历有5种：for循环，增强for循环，Iterator，Lambda表达式，ListIterator
        * */

        List<String> list = new ArrayList<>();
        list.add("test");
        list.add("aaa");
        list.add("bbb");
        list.add(1,"ccc");
        list.set(0, "ddd");
        list.remove(0);
        System.out.println(list);

        //for循环遍历
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

        //增强for循环遍历
        for (String s : list) {
            System.out.println(s);
        }

        //Iterator遍历
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        //Lambda表达式遍历
        list.forEach(s -> System.out.println(s));

        /*
        * ListIterator是Iterator的子接口，功能更强大
        * 方法：hasNext(), next(), hasPrevious(), previous(), add(E e), set(E e), remove()
        * 这些方法使得能在迭代器遍历时 对集合进行新增、删除、修改，且能双向遍历，而Iterator只能单向遍历且只有删除方法
        * */
        ListIterator<String> lit = list.listIterator();
        while (lit.hasNext()) {
            System.out.println(lit.next());
        }
    }
}
