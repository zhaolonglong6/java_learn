package com.zll.time;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class InstantTest {
    static void main() {
        /*
        * Instant类表示时间线上的一个点，通常用于表示时间点。
        * 静态方法：
        * 1.now() 获取当前时间的Instant对象
        * 2.ofEpochMilli(long epochMilli) 获取指定毫秒时间的Instant对象
        * 3.ofEpochSecond(long epochSecond, int nano) 获取指定秒和纳秒时间的Instant对象
        * 4.ofEpochSecond(long epochSecond) 获取指定秒时间的Instant对象
        * */
        Instant i = Instant.now();
        System.out.println(i);

        Instant i2 = Instant.ofEpochMilli(100L);
        System.out.println(i2);

        Instant i3 = Instant.ofEpochSecond(1L);
        System.out.println(i3);

        Instant i4 = Instant.ofEpochSecond(1L, 100000000L);
        System.out.println(i4);

        /*
        * 实例方法：
        * 1.atZone(ZoneId zone) 获取指定时区的ZonedDateTime对象
        * 2.isAfter(Instant other) 判断是否在指定Instant对象之后
        * 3.isBefore(Instant other) 判断是否在指定Instant对象之前
        *
        * 4.minus相关方法 减去指定时间
        * 5.plus相关方法 加上指定时间
        * */

        Instant i5 = Instant.now();
        ZonedDateTime zdt = i5.atZone(ZoneId.systemDefault());
        System.out.println(zdt);

        Instant i6 = Instant.ofEpochSecond(1000000000L);
        Instant i7 = Instant.ofEpochSecond(2000000000L);
        System.out.println(i6.isBefore(i7));
        System.out.println(i6.isAfter(i7));

        System.out.println(i7);
        Instant i8 = i7.minusMillis(1000L);
        System.out.println(i8);
        Instant i9 = i7.plusSeconds(360L);
        System.out.println(i9);
    }
}
