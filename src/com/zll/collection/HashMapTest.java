package com.zll.collection;

import java.util.HashMap;
import java.util.StringJoiner;
import java.util.TreeMap;

public class HashMapTest {
    static void main() {
        /*
        * HashMap 底层也是哈希表结构，和HashSet一样，存的话以key为主，如果有了则覆盖而不是舍弃
        * 依赖hashcode()和equals()方法保证键的唯一
        * 如果键存的的是自定义对象，需要重写hashcode()和equals()方法
        *
        * LinkedHashMap 是HashMap的子类，它维护了一个双向链表，用来记录元素键的插入顺序,保证存取顺序一致
        * 底层仍然是哈希表结构，和LinkedHashSet一样
        *
        * TreeMap 底层是红黑树结构，保证键的排序，默认升序，和TreeSet一样，但是这里排序用的是键，值不参与
        * */

        HashMap<String, Integer> hm = new HashMap<>();

        /*
        * 练习1：
        * 统计字符串中每个字符出现的次数，并按顺序输出字符和数量，数量用括号括起来
        * 字符串为 ccabddecabdacc
        * */
        String str = "ccabddecabdacc";
        TreeMap<Character, Integer> tm = new TreeMap<>();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            System.out.println(c);
            if(tm.containsKey(c)){
                Integer v = tm.get(c);
                v++;
                tm.put(c, v);
            }else{
                tm.put(c, 1);
            }
        }
        //StringBuilder sb = new StringBuilder();
        //tm.forEach((k, v) -> {
        //    sb.append(k).append('(').append(v).append(')').append(' ');
        //});
        //System.out.println(sb.toString());
        StringJoiner sj = new StringJoiner(" ");
        tm.forEach((k, v) -> {
            sj.add(k + "(" + v + ")");
        });
        System.out.println(sj.toString());
    }
}
