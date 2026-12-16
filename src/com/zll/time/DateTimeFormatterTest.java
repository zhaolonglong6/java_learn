package com.zll.time;

import java.time.Instant;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class DateTimeFormatterTest {
    static void main() {
        /*
        * DateTimeFormatter类用于格式化和解析日期时间。
        * 静态方法：
        * 1.ofPattern(String pattern) 根据指定的模式创建DateTimeFormatter对象
        * 2.format(TemporalAccessor temporal) 将日期时间格式化为字符串
        * */
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss EE a");
        ZonedDateTime zdt = ZonedDateTime.now();
        String today = dtf.format(zdt);
        System.out.println(today);
    }
}
