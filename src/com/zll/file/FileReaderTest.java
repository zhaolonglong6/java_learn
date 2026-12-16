package com.zll.file;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class FileReaderTest {
    static void main() throws IOException {
        /*
        * FileReader：字符输入流，从文件中读取字符，字符流底层也是字节流
        *
        * 读取操作：
        *   1.创建对象 FileReader fr = new FileReader("file.txt");
        *   2.读取字符 fr.read()、fr.read(char[] c)、fr.read(char[] c, int off, int len)
        *       fr.read()
        *       一个一个字节读，遇到中文就会按照对应的编码格式一次读多个字节
        *       返回值：返回读取的字符所在位置的int值，需要强制类型转换，文件末尾返回-1
        *       fr.read(char[] c)会读取、解码和强转一步到位，存到字符数组c中
        *   3.关闭流 fr.close();
        *
        * 底层：
        * ① 字符输入流-创建对象，new FileReader
        * 底层关联目标文件，并初始化一块默认长度为 8192 的字节缓冲区。
        * ② 读取数据，执行read的那一刻
        * 先检查缓冲区里是否还有未读的数据。缓冲区有数据：直接从缓冲区取数据（内存读取，更快）。
        * 缓冲区没有数据：从文件中批量拉取数据尽量填满缓冲区；若文件里也已经没有数据，则返回 -1。
        *
        * 注意：字符流有缓冲区，字节流没有
        * */

        //单个字符读取
        FileReader fr = new FileReader("file.txt");
        int b;
        while((b = fr.read()) != -1){
            //b是字符集对应的int
            System.out.print((char)b);
        }
        fr.close();

        //字符数组读取
        FileReader fr2 = new FileReader("file.txt");
        char[] c = new char[2];
        int len;
        while((len = fr2.read(c)) != -1){
            System.out.print(new String(c, 0, len));
        }
        fr2.close();
    }
}
