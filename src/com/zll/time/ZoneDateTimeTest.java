package com.zll.time;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class ZoneDateTimeTest {
    static void main() {
        /*
        * ZonedDateTime类表示带时区的时间，通常用于表示具体的时间点。
        * 静态方法：
        * 1.now() 获取当前时间的ZonedDateTime对象
        * 2.of(int year, int month, int day, int hour, int minute, int second, int nano, ZoneId zone) 获取指定时间的ZonedDateTime对象
        * 3.ofInstant(Instant instant, ZoneId zone) 获取指定时间的ZonedDateTime对象
        * */
        ZonedDateTime zdt = ZonedDateTime.now();
        System.out.println(zdt);

        ZonedDateTime zdt2 = ZonedDateTime.of(2020, 1, 1, 1, 1, 1, 1, ZoneId.systemDefault());
        System.out.println(zdt2);

        ZonedDateTime zdt3 = ZonedDateTime.ofInstant(Instant.ofEpochSecond(60L), ZoneId.systemDefault());
        System.out.println(zdt3);

        /*
        * 实例方法：
        * 1.with 相关方法 修改 年、月、日、时、分、秒、毫秒
        * 2.plus 相关方法 增加 年、月、日、时、分、秒、毫秒
        * 3.minus 相关方法 减去 年、月、日、时、分、秒、毫秒
        * */
        ZonedDateTime zdt4 = zdt.withYear(2020);
        System.out.println(zdt4);
        ZonedDateTime zdt5 = zdt.plusYears(1);
        System.out.println(zdt5);
        ZonedDateTime zdt6 = zdt.minusYears(1);
        System.out.println(zdt6);
    }
}
