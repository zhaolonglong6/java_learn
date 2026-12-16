package com.zll.p6;

import java.math.BigDecimal;
import java.math.BigInteger;

public class BigIntegerTest {
    public static void main(String[] args) {
        /*
         * 当数字超出了 int 和 long 的取值范围时，就可以使用它
         * BigInteger.ZERO  // 0
         * BigInteger.ONE   // 1
         * BigInteger.TWO   // 2
         * 不可变对象
         * BigInteger 不能直接使用 + - * / 进行运算
         *   加法	add()	a.add(b)
         *   减法	subtract()	a.subtract(b)
         *   乘法	multiply()	a.multiply(b)
         *   除法	divide()	a.divide(b)
         *   取余	remainder()	a.remainder(b)
         *   除法取余	divideAndRemainder()	a.divideAndRemainder(b)
         *   比较大小	compareTo()	a.compareTo(b) -1小于, 0等于, 1大于
         *
         * */

        //字符串创建
        BigInteger bi = new BigInteger("123456789012345678901234567890");
        System.out.println(bi);

        //long创建
        long c = 111111L;
        BigInteger x = BigInteger.valueOf(c);
        System.out.println(x);
    }
}
