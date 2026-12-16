package com.zll.p6;

public class IntegerTest {
    static void main() {
        // 值在对象
        Integer i = new Integer("123");
        System.out.println(i);
        Integer o = Integer.valueOf("123");
        System.out.println(o);
        Integer c = Integer.valueOf(456);
        System.out.println(c);

        //背后用的valueOf
        Integer x = 1;

        //先用intValue转成int，算完后转回来valueOf
        System.out.println(o+c);

        /*
        * Integer.parseInt()
        * String转Integer,字符串中不允许有非数字字符
        *
        * */

    }
}
