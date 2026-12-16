package com.zll.lambda;

import java.util.Arrays;
import java.util.Comparator;

public class ArraysTest {
    static void main() {
        /*
         * Arrays.sort(arr);排序
         * Arrays.binarySearch(arr, key);二分查找
         * Arrays.toString(arr);转字符串
         * Arrays.copyOf(arr, newLength);扩容
         * Arrays.copyOfRange(arr, from, to);截取
         * Arrays.fill(arr, value);填充
         * */
        Integer[] arr = {1, 5, 3, 4, 2};

        //排序
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));

        //排序匿名内部类
        Arrays.sort(arr, new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o2 - o1;
            }
        });
        System.out.println(Arrays.toString(arr));

        //二分查找元素所在索引，若不存在则返回应插入的位置的索引-1
        int index = Arrays.binarySearch(arr, 3);
        int index2 = Arrays.binarySearch(arr, 6);
        System.out.println(index + " " + index2);

        //copyOf，复制，如果长度小于原数组则截取，如果长度大于原数组则填充声明时的默认值 如int->0,integer->null
        int[] arr2 = {1, 2, 3};
        int[] newArr = Arrays.copyOf(arr2, 10);
        System.out.println(Arrays.toString(newArr));

        //copyOfRange截取,左闭右开
        int[] arr3 = {1,2,3,4,5,6};
        System.out.println(Arrays.toString(Arrays.copyOfRange(arr3, 1, 3)));

        //fill填充，会覆盖原本的值
        int[] arr4 = {1,2,3,4,5,6};
        Arrays.fill(arr4, 1);
        System.out.println(Arrays.toString(arr4));

    }

}
