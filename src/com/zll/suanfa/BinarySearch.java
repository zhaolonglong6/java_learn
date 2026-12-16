package com.zll.suanfa;

public class BinarySearch {
    /*
    * 二分查找：
    * 要求：数组必须是有序的
    * 思路：
    * 1. 找中间索引mid = (left + right) / 2
    * 2. 如果中间元素arr[mid] = key，返回mid
    * 3. 如果中间元素arr[mid] > key, 向左查找，right = mid - 1
    * 4. 如果中间元素arr[mid] < key, 向右查找，left = mid + 1
    * 5. 如果left >= right，说明没有找到，返回-1
    * 6. 如果没有找到，返回-1
    */
    public static int binarySearch(int[] arr, int key) {
        int left = 0;
        int right = arr.length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (arr[mid] == key) {
                return mid;
            } else if (arr[mid] > key) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return -1;
    }
}
