package com.zll.p6;

public class StringBuildTest {
    static void main() {
        //类似容器，可以往里塞东西
        //可变字符串
        StringBuilder sb = new StringBuilder();//空参构造
        StringBuilder sb2 = new StringBuilder("hello");//带参构造

        System.out.println(sb);
        System.out.println(sb2);

        /*
        * StringBuilder方法
        * append添加
        * insert插入,指定位置
        * replace替换
        * length获取长度
        * reverse反转
        * delete删除
        * toString转换成字符串
        * */
        sb.append("你好，我是");//添加
        System.out.println(sb);

        System.out.println(sb.length());
        System.out.println(sb.toString());
        System.out.println(sb.reverse());
        System.out.println(sb.delete(0, 2));
        System.out.println(sb);
    }
}
