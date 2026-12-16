package com.zll.time;

import java.util.Date;

public class DateTest {
    public static void main(String[] args) {
        //空参构造方法，获取当前时间
        Date date = new Date();
        System.out.println(date);
        //带参构造方法，获取指定时间，long类型(时间戳毫秒级)
        Date date2 = new Date(0L);
        System.out.println(date2);

        //getTime()方法，获取时间戳毫秒级，时间比较可以都转化为时间戳比较
        long time = date.getTime();
        System.out.println(time);

        //setTime()方法，设置时间戳毫秒级 long
        date.setTime(77790088760L);
        System.out.println(date);
    }
}
