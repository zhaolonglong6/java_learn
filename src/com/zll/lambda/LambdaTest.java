package com.zll.lambda;

import java.util.Arrays;
import java.util.Comparator;

public class LambdaTest {
    static void main() {
        /*
        * lambda 表达式
        * 规则：函数式接口的匿名内部类的简写，接口是函数式接口，即接口中只有一个抽象方法,接口要有@FunctionalInterface注解
        * @FunctionalInterface注解：检查接口是否是函数式接口，不是则报错
        * 语法：(参数列表) -> {方法体}
        * 类似js的箭头函数
        * */


        Integer[] arr = {1, 5, 3, 4, 2};

        //原arrays.sort排序，逆序
        Arrays.sort(arr, new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o2 - o1;
            }
        });
        System.out.println(Arrays.toString(arr));
        //lambda正序
        Arrays.sort(arr, (o1, o2) -> o1 - o2);
        System.out.println(Arrays.toString(arr));
    }
}
