package com.zll.time;

import java.time.LocalTime;

public class LocalTimeTest {
    static void main() {
        /*
        * LocalTime类表示不带时区的时间。
        * 静态方法：
        * 1.now() 获取当前时间的LocalTime对象
        * 2.of(int hour, int minute, int second) 获取指定时间的LocalTime对象
        * */
        LocalTime lt = LocalTime.now();
        System.out.println(lt);
        LocalTime lt2 = LocalTime.of(12, 30, 45);
        System.out.println(lt2);

        /*
        * getHour() 获取小时
        * getMinute() 获取分钟
        * getSecond() 获取秒
        * */
        System.out.println(lt.getHour());
        System.out.println(lt.getMinute());
        System.out.println(lt.getSecond());

        /*
        * with相关 修改
        * plus相关 增加
        * minus相关 减少
        * */
        System.out.println(lt.withHour(13));
        System.out.println(lt.withMinute(30));
        System.out.println(lt.withSecond(45));

        System.out.println(lt.plusHours(1));
        System.out.println(lt.plusMinutes(30));
        System.out.println(lt.plusSeconds(45));

        System.out.println(lt.minusHours(1));
        System.out.println(lt.minusMinutes(30));
        System.out.println(lt.minusSeconds(45));
    }
}
