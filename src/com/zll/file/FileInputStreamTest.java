package com.zll.file;

import java.io.FileInputStream;
import java.io.IOException;

public class FileInputStreamTest {
    static void main() throws IOException {
        /*
        * FileInputStream：文件输入流，用于从文件中读取数据，字节流
        * 书写细节：
        *   1.创建字节输入流对象：FileInputStream fis = new FileInputStream("路径");
        *   第一个参数是字符串表示的路径或者File对象，如果文件不存在，会抛出FileNotFoundException
        *
        *   2.读数据：fis.read() 方法读取一个字节，返回值是int类型
        *   返回值是int类型，也就是ASCII码对应的数字，如果返回-1表示读取完毕，要显示内容需要将int类型转换为char类型
        *   带参方法：
        *       fis.read(byte[] b) 读取字节数组，返回值是int[]，表示读取的字节，如果返回-1表示读取完毕
        *       fis.read(byte[] b, int off, int len) 读取字节数组，开始位置是off，读取长度是len
        *
        *   3.关闭流：fis.close()
        *   每次使用完流后都要释放资源，否则会占用，无法进行其他操作
        *
        * */

        //一个字节一个字节读取
        long startTime = System.currentTimeMillis();
        FileInputStream fis = new FileInputStream("aaa.txt");
        int b;
        while ((b = fis.read()) != -1) {
            //类型转换
            System.out.print((char) b);
        }
        System.out.println();
        fis.close();
        long endTime = System.currentTimeMillis();
        System.out.println("耗时：" + (endTime - startTime) + "ms");

        //一个字节数组一个字节数组读取
        long startTime2 = System.currentTimeMillis();
        FileInputStream fis2 = new FileInputStream("aaa.txt");
        byte[] b2 = new byte[20];
        int len;
        while ((len = fis2.read(b2)) != -1) {
            //类型转换
            System.out.print(new String(b2, 0, len));
        }
        System.out.println();
        fis2.close();
        long endTime2 = System.currentTimeMillis();
        System.out.println("耗时：" + (endTime2 - startTime2) + "ms");
    }
}
