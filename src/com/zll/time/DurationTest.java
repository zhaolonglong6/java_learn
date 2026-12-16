package com.zll.time;

import java.time.Duration;
import java.time.LocalDateTime;

public class DurationTest {
    static void main() {
        /*
        * Duration类表示两个时间之间的持续时间，例如秒或毫秒。
        * 静态方法：
        * between(Temporal start, Temporal end) 获取两个时间之间的持续时间,第二个参数减去第一个参数
        * 实例方法：
        * toHours() 获取小时数
        * toMinutes() 获取分钟数
        * toSeconds() 获取秒数
        * */
        LocalDateTime start = LocalDateTime.of(2023, 10, 1, 12, 0, 0);
        LocalDateTime end = LocalDateTime.of(2023, 10, 1, 12, 30, 0);
        Duration duration = Duration.between(start, end);
        System.out.println(duration.toHours()); // 0
        System.out.println(duration.toMinutes()); // 30
        System.out.println(duration.toSeconds()); // 1800
    }
}
