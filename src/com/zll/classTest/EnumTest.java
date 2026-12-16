package com.zll.classTest;

public class EnumTest {
    static void main() {
        OnlineStatus status = OnlineStatus.ONLINE;
        System.out.println(status.getName());

        System.out.println("----------------");

        OnlineStatus[] statuses = OnlineStatus.values();
        for (int i = 0; i < statuses.length; i++) {
            System.out.println(statuses[i].getName());
        }

        System.out.println("----------------");

        OnlineStatus statusx = OnlineStatus.valueOf("ONLINE");
        System.out.println(statusx.getName());
    }
}

enum OnlineStatus {
    /*
    * 1.每一个枚举项，都是该枚举类的对象，每一个对象都是通过构造方法创建出来的
      2.枚举项在底层其实就是常量.默认用public static final修饰
      3.枚举类的第一行上必须是枚举项，枚举项之间用逗号隔开，以分号作为结尾
      4.枚举类的构造方法必须是private修饰，不让外界创建本类的对象
      5.编译器会给枚举类新增两个默认存在的方法:values()，valueOf()
      * values():返回一个包含所有枚举项的数组
      * valueOf():返回枚举项
    * */

    ONLINE("在线"), OFFLINE("离线"), AWAY("未知");
    private String name;

    private OnlineStatus(String name) {
        System.out.println("构造方法被调用了 " + name);
        this.name = name;
    }

    public String getName() {
        return name;
    }
}