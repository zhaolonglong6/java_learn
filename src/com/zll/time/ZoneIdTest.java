package com.zll.time;

import java.time.ZoneId;
import java.util.Set;

public class ZoneIdTest {
    public static void main(String[] args) {
        /*
        * ZoneId:时区
        * 静态方法：getAvailableZoneIds()、systemDefault()、of()
        * 1.获取所有时区ID
        * */
        Set<String> zoneIds = ZoneId.getAvailableZoneIds();
        System.out.println(zoneIds);

        /*
        * 2.获取系统默认时区
        * */
        ZoneId zoneId = ZoneId.systemDefault();
        System.out.println(zoneId);

        /*
        * 3.获取指定时区
        * 传入时区ID字符串，返回对应的ZoneId对象
        * */
        ZoneId zoneId1 = ZoneId.of("Asia/Shanghai");
        System.out.println(zoneId1);
    }
}
