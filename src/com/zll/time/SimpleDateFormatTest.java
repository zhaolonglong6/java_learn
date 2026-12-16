package com.zll.time;

import java.text.SimpleDateFormat;
import java.util.Date;

public class SimpleDateFormatTest {
    public static void main(String[] args) {
        /*
        * SimpleDateFormat有2个方法，格式化和解析
        * 格式化：日期->字符串 format
        * 解析：字符串->日期 parse
        * */

        //空参构造,会转化默认格式 2026/11/4 10:30
        SimpleDateFormat sdf = new SimpleDateFormat();
        String str = sdf.format(new Date());
        System.out.println(str);

        //带参构造,会转化指定格式
        SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String str2 = sdf2.format(new Date());
        System.out.println(str2);

        //反向解析
        //parse的参数要和调用它的SimpleDateFormat实例的构造参数格式一致
        try {
            Date date = sdf2.parse("2026-11-04 10:30:00");
            System.out.println(date);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
