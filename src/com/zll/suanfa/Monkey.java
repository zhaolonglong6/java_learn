package com.zll.suanfa;

public class Monkey {
    static void main() {
        /*
        * 猴子吃桃
        * 每天吃一半+1个，吃到10天后只剩1个桃子，问有多少桃子
        * */

        System.out.println(getSum(0));
    }

    public static int getSum(int day){
        /*
        * f10 = 1
        * f9 = f10+1 *2
        * f8 = f9+1 *2
        * ...
        * f0 = f1+1 *2
        * */
        if(day == 10) return 1;
        return (getSum(day+1)+1)*2;
    };
}
