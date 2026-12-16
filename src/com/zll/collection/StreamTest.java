package com.zll.collection;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamTest {
    static void main() {
        /*
         * Stream流API
         * 1.单列集合用Collection接口的默认方法stream()
         * 2.双列集合用Map接口的默认方法entrySet()，返回Set<Map.Entry<K,V>>，从而可以使用stream()
         * 3.数组用Arrays类的静态方法stream(T[] arr)
         * 4.零散数据用Stream接口的静态方法of(T...value),可变参数可以传数组，但是只能传引用类型的数组，基本数据类型会被当成一个元素
         *   放到Stream中；它不会自动装箱拆箱
         *
         * Stream流的中间方法，常用的7个：
         * 1.filter 过滤
         * 2.map 和js中的map方法一样，用于对Stream中的元素进行操作
         * 3.limit(x) 截取0~x的元素
         * 4.skip(x) 跳过前x个元素
         * 5.distinct() 去重，底层是hashSet，依据元素的hashCode()和equals()方法，对象类型需要重写这两个方法
         * 6.concat() 连接两个Stream，返回一个包含两个Stream所有元素的Stream
         * 7.sorted() 排序，默认是升序，可以传重写比较器
         *
         * Stream流的终端方法，常用的4个：
         * 1.forEach() 遍历
         * 2.count() 统计个数
         * 3.toArray() 转换为数组，无参就返回Object[]，有参就返回指定类型的数组
         * 4.collect() 收集，将Stream中的元素收集到一个集合中
         *      有参方法：
         *       Collectors.toList() 收集到一个List中
         *       Collectors.toSet() 收集到一个Set中
         *       Collectors.toMap() 收集到一个Map中，需要传两个参数，一个key的函数式接口，一个value的函数式接口
         * */

        //单列
        List<String> list = new ArrayList<>();
        Collections.addAll(list, "a", "b", "c", "d");
        list.stream().forEach(s -> System.out.println(s));

        //双列
        Map<String, String> map = new HashMap<>();
        map.put("a", "a");
        map.put("b", "b");
        map.put("c", "c");
        map.entrySet().stream().forEach(e -> System.out.println(e.getKey() + ":" + e.getValue()));

        //数组
        int[] arr = {1, 2, 3, 4};
        Arrays.stream(arr).forEach(s -> System.out.println(s));

        //零散数据，数据类型要一致
        Stream.of(1, 2, 3, 4).forEach(s -> System.out.println(s));
        Stream.of(arr).forEach(s -> System.out.println(s));

        //流的中间方法
        ArrayList<String> list2 = new ArrayList<>();
        Collections.addAll(list2, "孙悟空", "猪八戒", "沙僧", "唐僧", "白骨精", "孙悟空");
        list2.stream().filter(s -> s.length() > 2).forEach(s -> System.out.println(s));
        System.out.println("============");
        list2.stream().map(s -> s.length()).forEach(s -> System.out.println(s));
        System.out.println("============");
        list2.stream().limit(2).forEach(s -> System.out.println(s));
        System.out.println("============");
        list2.stream().skip(2).forEach(s -> System.out.println(s));
        System.out.println("============");
        list2.stream().distinct().forEach(s -> System.out.println(s));
        System.out.println("============");
        Stream.concat(list.stream(), list2.stream()).forEach(s -> System.out.println(s));
        System.out.println("============");
        list2.stream().sorted((s1, s2) -> {
            if(s1.length() - s2.length() != 0){
                return s1.length() - s2.length();
            }else{
                return s1.compareTo(s2);
            }
        }).forEach(s -> System.out.println(s));

        System.out.println("----------终端方法-----------");

        //终端方法
        long count = list2.stream().filter(s -> s.length() > 2).count();
        System.out.println(count);
        Object[] array = list2.stream().toArray();
        System.out.println(Arrays.toString(array));
        // i这个参数其实是数组的长度，new String[i]是初始化长度为i的数组
        String[] arr1 = list2.stream().toArray(i -> new String[i]);
        System.out.println(Arrays.toString(arr1));

        List<String> lt = new ArrayList<>();
        Collections.addAll(lt,"zhangsan-18", "lisi-19", "wangwu-20");
        List<String> col = lt.stream()
                .map(s -> s.split("-")[0])
                .collect(Collectors.toList());
        System.out.println(col);
        Set<String> set = lt.stream()
                .map(s -> s.split("-")[0])
                .collect(Collectors.toSet());
        System.out.println(set);

        /*
        * Collectors.toMap()的参数：
        * 两个Function接口，一个用于生成key，一个用于生成value，
        * new Function的2个参数第一个是stream的元素，第二个是key的值
        * new Function的2个参数第一个是stream的元素，第二个是value的值
        * apply方法返回的值是key或value，参数则为stream的元素
        * */
        Map<String, Integer> m = lt.stream()
                .collect(Collectors.toMap(
                        new Function<String, String>() {
                            @Override
                            public String apply(String s) {
                                return s.split("-")[0];
                            }
                        },
                        new Function<String, Integer>() {
                            @Override
                            public Integer apply(String s) {
                                return Integer.parseInt(s.split("-")[1]);
                            }
                        }
                ));
        //简化为lambda表达式
        Map<String, Integer> mp = lt.stream()
                .collect(Collectors.toMap(
                        s -> s.split("-")[0],
                        s -> Integer.parseInt(s.split("-")[1])
                ));
        System.out.println(mp);
    }
}

