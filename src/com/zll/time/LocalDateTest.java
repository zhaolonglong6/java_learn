package com.zll.time;

import java.time.LocalDate;

public class LocalDateTest {
    static void main() {
        /*
        * LocalDate类表示不带时区的日期。
        * 静态方法：
        * 1.now() 获取当前日期的LocalDate对象
        * 2.of(int year, int month, int day) 获取指定日期的LocalDate对象
        * */
        LocalDate ld = LocalDate.now();
        System.out.println(ld);
        LocalDate ld2 = LocalDate.of(2020, 1, 1);
        System.out.println(ld2);

        /*
        * 实例方法：
        * getYear() 获取年份
        * getMonthValue() 获取月份； getMonth() 获取月份对象后.getValue()
        * getDayOfMonth() 获取日
        * getDayOfWeek() 获取星期几 WEDNESDAY
        * */
        System.out.println(ld.getYear());
        System.out.println(ld.getMonth()); // NOVEMBER
        System.out.println(ld.getMonthValue());// 11
        System.out.println(ld.getDayOfMonth());
        System.out.println(ld.getDayOfWeek().getValue()); //3

        /*
        * with 相关 修改
        * plus 相关 增加
        * minus 相关 减少
        * */
        System.out.println(ld.withYear(2020)); // 2020-11-04
        System.out.println(ld.withMonth(12)); // 2026-12-04
        System.out.println(ld.withDayOfMonth(1)); // 2023-11-01

        System.out.println(ld.plusYears(1)); // 2027-11-04
        System.out.println(ld.plusMonths(1)); // 2026-12-04
        System.out.println(ld.plusDays(1));//2026-11-05

        System.out.println(ld.minusYears(1)); // 2025-11-04
        System.out.println(ld.minusMonths(1)); // 2026-10-04
        System.out.println(ld.minusDays(1)); // 2026-11-03
    }
}
