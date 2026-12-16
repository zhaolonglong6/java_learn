package com.zll.collection;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class MapTest {
    static void main() {
        /*
        * Map：双列集合接口，键值对存储
        * 方法：
        * put(Object key, Object value)：将指定的键值对存储到Map集合中
        * get(Object key)：根据指定的键，在Map集合中获取对应的值
        * remove(Object key)：根据指定的键，删除该键值对
        * containsKey(Object key)：判断Map集合中是否包含指定的键
        * containsValue(Object value)：判断Map集合中是否包含指定的值
        * size()：获取Map集合中键值对的个数
        * isEmpty()：判断Map集合是否为空
        * clear()：清空Map集合中的所有键值对
        * */

        Map<String, String> map = new HashMap<>();
        map.put("1", "one");
        map.put("2", "two");
        map.put("3", "three");
        System.out.println(map);

        //get获取值
        System.out.println(map.get("1"));

        //删除
        System.out.println(map.remove("1"));

        //是否包含键
        System.out.println(map.containsKey("1"));

        //是否包含值
        System.out.println(map.containsValue("two"));

        //获取键值对个数
        System.out.println(map.size());

        //判断是否为空
        System.out.println(map.isEmpty());

        //清空
        //map.clear();
        System.out.println(map);

        /*
        * 循环：lambda表达式、增强for循环(keySet、entrySet)
        * */

        //lambda表达式
        map.forEach(new BiConsumer<String, String>() {
            @Override
            public void accept(String key, String value) {
                System.out.println(key + "/" + value);
            }
        });
        map.forEach((key, value) -> System.out.println(key + "\\" + value));

        //增强for + get()方法
        //keySet()：获取所有键的集合
        //entrySet()：获取所有键值对的集合
        for (String key : map.keySet()) {
            System.out.println(key + "?" + map.get(key));
        }

        //增强for + entrySet()
        //getKey()：获取键，getValue()：获取值
        for (Map.Entry<String, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + "*" + entry.getValue());
        }
    }

}
