package com.zll.collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class CollectionTest {
    static void main() {
        /*
        * 集合Collection，分为List和Set
        * 顶级接口：Collection
        * 方法：add，remove，contains，size，isEmpty，clear，iterator
        * 遍历方式：增强for循环，Iterator，Lambda表达式
        * */
        Collection<String> col = new ArrayList<>();
        col.add("aaa");
        col.add("bbb");
        col.add("ccc");

        System.out.println(col);

        //删除规则，没找到返回false，找到并删除返回true
        boolean removed = col.remove("bbb");
        System.out.println(removed + ", " + col);

        //判断集合中是否包含某个元素，包含返回true，不包含返回false，如果元素为对象，则调用对象的equals方法进行比较
        boolean contains = col.contains("aaa");
        System.out.println(contains);

        //长度
        System.out.println(col.size());

        //清空集合
        //col.clear();

        //是否为空
        System.out.println(col.isEmpty());


        //增强for循环
        for (String s : col) {
            System.out.println(s);
        }

        //迭代器循环, hasNext()方法判断是否还有下一个元素，next()方法获取下一个元素，it.remove()方法删除当前元素
        //迭代结束后，指针会指向集合的末尾，无法继续遍历，除非重新获取迭代器
        Iterator<String> it = col.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        //lambda表达式循环
        col.forEach(s -> System.out.println(s));
    }
}
