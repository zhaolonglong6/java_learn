package com.zll.file;

import java.io.FileWriter;
import java.io.IOException;

public class FileWriterTest {
    static void main() throws IOException {
        /*
        * FileWriter：字符输出流，向文件中写入字符
        * 写入操作：
        *   创建对象 FileWriter fw = new FileWriter("路径",boolean append);
        *   写入数据：
        *       fw.write(int ch);
        *       fw.write(char[] c);
        *       fw.write(char[] c, int off, int len);
        *       fw.write(String str);
        *   关闭流 fw.close();
        *
        * 底层：
        * 有个缓冲区，默认长度为8192，写入数据时先写入缓冲区，当缓冲区满时才写入文件
        * 当缓冲区满时，会自动刷新缓冲区，写入文件，但不会自动关闭流
        * 用flush()方法可以手动刷新缓冲区，写入文件
        * close()方法会自动刷新缓冲区，写入文件，然后关闭流
        *
        * */
        FileWriter fw = new FileWriter("bbb.txt",true);
        fw.write("\n测试写入\n");
        fw.write(97);
        fw.write(new char[]{'你','好','呀'});
        fw.write(new char[]{'A','B','C'},0,2);
        fw.close();
    }
}
