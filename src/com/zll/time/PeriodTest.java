package com.zll.time;

import java.time.LocalDate;
import java.time.Period;

public class PeriodTest {
    static void main() {
        /*
        * Period类表示两个日期之间的持续时间，例如年、月、日。
        * 静态方法：
        * between(LocalDate start, LocalDate end) 获取两个日期之间的持续时间,第二个参数减去第一个参数
        * 实例方法：
        * getYears() 获取年数
        * getMonths() 获取月数
        * getDays() 获取天数
        * toTotalMonths() 获取总月数
        * */

        Period p1 = Period.between(LocalDate.of(2023, 1, 1), LocalDate.of(2023, 10, 1));
        System.out.println(p1.getYears());
        System.out.println(p1.getMonths());
        System.out.println(p1.getDays());
        System.out.println(p1.toTotalMonths());
    }
}
