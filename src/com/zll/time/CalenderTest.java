package com.zll.time;

import java.util.Calendar;
import java.util.Date;

public class CalenderTest {
    static void main() {
        /*
        * 日历类Calendar
        * 1.不能实例化，需要调用静态方法getInstance(),返回一个数组，默认当前时间的对象
        * 2.方法：
        *   getTime() 获取时间对象
        *   setTime() 设置时间对象
        *   get() 获取指定字段的值
        *   set() 设置指定字段的值
        *   add() 对指定字段进行加减
        *
        *   月份从0开始，0-11分别表示1-12月
        *   DAY_OF_MONTH表示一个月中的第几天
        *
        *   周几从1开始，1-7分别表示周天-周六
        * */

        Calendar calendar = Calendar.getInstance();
        System.out.println(calendar);

        System.out.println(calendar.getTime());
        calendar.setTime(new Date(899988766755L));
        System.out.println(calendar.getTime());

        System.out.println(calendar.get(Calendar.YEAR));
        System.out.println(calendar.get(Calendar.MONTH));
        System.out.println(calendar.get(Calendar.DAY_OF_MONTH));
        System.out.println(calendar.get(Calendar.HOUR));
        System.out.println(calendar.get(Calendar.MINUTE));
        System.out.println(calendar.get(Calendar.SECOND));

        calendar.set(Calendar.YEAR, 2020);//设置年份为2020

        calendar.add(Calendar.YEAR, 1);//对年份进行加
        System.out.println(calendar.get(Calendar.YEAR));

    }
}
