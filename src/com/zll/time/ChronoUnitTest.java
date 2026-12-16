package com.zll.time;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class ChronoUnitTest {
    static void main() {
        /*
         * ChronoUnit类表示时间单位，持续时间，例如年、月、日、时、分、秒等。
         * 静态方法：
         * between(Temporal start, Temporal end) 获取两个时间之间的差值，第二个参数减去第一个参数
         * */

        LocalDateTime today = LocalDateTime.now();
        LocalDateTime tomorrow = LocalDateTime.now().plusDays(1);
        long hours = ChronoUnit.HOURS.between(today, tomorrow);
        System.out.println("比较小时：" + hours);//24
        System.out.println("比较分钟：" + ChronoUnit.MINUTES.between(today, tomorrow));//1440
        System.out.println("比较秒：" + ChronoUnit.SECONDS.between(today, tomorrow));//86400
        System.out.println("比较天：" + ChronoUnit.DAYS.between(today, tomorrow));//1
        System.out.println("比较周：" + ChronoUnit.WEEKS.between(today, tomorrow));//0
        System.out.println("比较月：" + ChronoUnit.MONTHS.between(today, tomorrow));//0
        System.out.println("比较年：" + ChronoUnit.YEARS.between(today, tomorrow));//0
        System.out.println("比较世纪：" + ChronoUnit.CENTURIES.between(today, tomorrow));//0
    }
}
