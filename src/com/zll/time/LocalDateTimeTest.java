package com.zll.time;

import java.time.LocalDateTime;

public class LocalDateTimeTest {
    static void main() {
        /*
        * LocalDateTime类表示不带时区的日期时间。
        * 静态方法：
        * 1.now() 获取当前日期时间的LocalDateTime对象
        * 2.of(int year, int month, int day, int hour, int minute, int second) 获取指定日期时间的LocalDateTime对象
        * */
        LocalDateTime ldt = LocalDateTime.now();
        System.out.println(ldt);
        LocalDateTime ldt2 = LocalDateTime.of(2023, 10, 1, 12, 30, 45);
        System.out.println(ldt2);

        /*
        * getYear() 获取年
        * getMonth() 获取月
        * getDayOfMonth() 获取日
        * getHour() 获取小时
        * getMinute() 获取分钟
        * getSecond() 获取秒
        * */
        System.out.println(ldt.getYear());
        System.out.println(ldt.getMonth().getValue());
        System.out.println(ldt.getDayOfMonth());
        System.out.println(ldt.getHour());
        System.out.println(ldt.getMinute());
        System.out.println(ldt.getSecond());

        System.out.println("---------------------------");

        /*
        * with相关 修改
        * plus相关 增加
        * minus相关 减少
        * */
        System.out.println(ldt.withYear(2024));
        System.out.println(ldt.withMonth(10));
        System.out.println(ldt.withDayOfMonth(1));
        System.out.println(ldt.withHour(12));
        System.out.println(ldt.withMinute(30));
        System.out.println(ldt.withSecond(45));

        System.out.println("---------------------------");

        System.out.println(ldt.plusYears(1));
        System.out.println(ldt.plusMonths(1));
        System.out.println(ldt.plusDays(1));
        System.out.println(ldt.plusHours(1));
        System.out.println(ldt.plusMinutes(30));
        System.out.println(ldt.plusSeconds(45));

        System.out.println("---------------------------");

        System.out.println(ldt.minusYears(1));
        System.out.println(ldt.minusMonths(1));
        System.out.println(ldt.minusDays(1));
        System.out.println(ldt.minusHours(1));
        System.out.println(ldt.minusMinutes(30));
        System.out.println(ldt.minusSeconds(45));
    }
}
