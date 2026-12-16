package com.zll.file;

import java.io.*;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public class PrintTest {
    static void main() throws IOException {
        /*
        * 打印流：
        * 只有输出功能，没有输入功能，有PrintStream字节打印流和PrintWriter字符打印流
        *
        * 构造方法：
        * PrintStream()、PrintWriter，有单参数、双参数、三参数的构造方法，字节打印流自动刷新；字符打印流不自动刷新，有缓冲区
        * 第一个参数有多种，可以传入FileOutputStream对象、File对象、字符串
        * 第二个参数表示自动刷新，布尔值，默认为false
        * 第三个参数是字符编码
        *
        * 方法：
        * write(int b)、print()、println()自带换行和自动刷新、printf()
        *
        * */

        //字节打印流
        PrintStream ps = new PrintStream("file.txt");
        ps.write(97);
        ps.println("哈哈");//自带换行、刷新
        ps.print(true);
        ps.close();

        //字符打印流
        PrintWriter pw = new PrintWriter(new FileOutputStream("file.txt"), true, StandardCharsets.UTF_8);
        pw.write("hello world");
        pw.println("哈哈");//自带换行、刷新
        pw.print(true);
        pw.close();
    }
}
