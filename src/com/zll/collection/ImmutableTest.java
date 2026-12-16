package com.zll.collection;

import java.util.*;

public class ImmutableTest {
    static void main() {
        /*
         * 不可变集合
         * Set、List、Map都有对应的不可变集合
         * 1.不可变集合一旦创建就不能添加、删除、修改元素
         * 2.它们都可以通过of方法创建不可变集合
         * 3.细节：Set不能重复，Map的key不能重复，且不能超过10个键值对，超过10个要用ofEntries方法
         *   因为可变参数只能在最后，且只能有一个可变参数;
         * 4.还可以直接用copyOf方法创建不可变集合（最常用）
         *
         * 可变参数： 类型...参数名
         * 例如：public static List<String> of(String...elements)
         * */

        List<String> list = List.of("a", "b", "c");

        Set<String> set = Set.of("a", "b", "c");

        Map<String, String> map = Map.of("a", "a", "b", "b", "c", "c");

        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("a", "a");
        hashMap.put("b", "b");

        //ofEntries方法
        Map<Object, Object> entries = Map.ofEntries(hashMap.entrySet().toArray(new Map.Entry[0]));
        System.out.println(entries);

        // copyOf方法，参数为对应的集合
        List<String> immutableList = List.copyOf(new ArrayList<>());
        Set<String> immutableSet = Set.copyOf(new HashSet<>());
        Map<String, String> immutableMap = Map.copyOf(hashMap);
        System.out.println(immutableMap);
    }
}
