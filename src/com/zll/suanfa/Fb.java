package com.zll.suanfa;

public class Fb {
    static void main() {
        /*
        * 爬楼梯，一次可以爬1级，也可以爬2级，求爬n级楼梯有多少种方法
        * */

        System.out.println(getNum(20));

    }

    public static int getNum(int n){
        if(n == 1 || n == 2) return n;
        return getNum(n-1) + getNum(n-2);
    }
}
