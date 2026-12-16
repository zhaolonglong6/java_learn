package com.zll.file;

import java.io.FileOutputStream;
import java.io.IOException;

public class FileOutputStreamTest {
    static void main() throws IOException {
        /*
        * FileOutputStream：文件输出流，用于将数据写入文件中
        * 书写细节：
        *   1.创建字节输出流对象：FileOutputStream fos = new FileOutputStream("路径",boolean append);
        *   第一个参数是字符串表示的路径或者File对象都可以,boolean append表示是否追加，true表示追加，false表示覆盖
        *   如果文件不存在，会创建一个新文件，但父级目录必须存在
        *   如果文件存在，会覆盖文件内容
        *
        *   2.写数据：fos.write(int b) 方法写入的参数是整数，但实际写到文件中的是数字对应的ASCII对应的字符
        *   fos.write(byte[] b) 方法写入的参数是字节数组，会写入数组中的所有字节
        *   fos.write(byte[] b, int off, int len) 方法写入的参数是字节数组，off是开始索引，len是个数
        *   换行：fos.write('\n'); 或者 fos.write('\r');或者直接加到字符串中
        *
        *   3.关闭流：fos.close()
        *   每次使用完流后都要释放资源，否则会占用，无法进行其他操作
        * */

        FileOutputStream fos = new FileOutputStream("aaa.txt");
        fos.write(97);
        fos.write('\n');
        FileOutputStream fos2 = new FileOutputStream("aaa.txt", true);
        String str = "dashabi\n";
        // str.getBytes() 方法返回值是字节数组，表示字符串中的所有字符
        fos2.write(str.getBytes());
        fos2.write("hello".getBytes());

        fos2.close();
    }
}
