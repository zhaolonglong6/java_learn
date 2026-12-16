package com.zll.file;

import java.io.*;

public class BufferedTest {
    static void main() throws IOException {
        /*
        * 缓冲流：提高流的读写效率
        *   BufferedInputStream  字节缓冲输入流
        *   BufferedOutputStream  字节缓冲输出流
        *   BufferedReader  字符缓冲输入流
        *   BufferedWriter  字符缓冲输出流
        *
        * 缓冲流自带一个长度为8192的缓冲区，字节流是byte，字符流是char
        * 缓冲区长度也可以通过构造方法进行指定，例如：
        *   BufferedInputStream bis = new BufferedInputStream(new FileInputStream("file.txt"), 1024);
        *
        * 字符缓冲流有特定的方法：
        *   readLine()  读取一行数据
        *   newLine()  跨任何系统换行
        * */

        //字节缓冲流
        BufferedInputStream bis = new BufferedInputStream(new FileInputStream("file.txt"));
        BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream("file复制.txt"));
        int b;
        while ((b = bis.read()) != -1) {
            bos.write(b);
        }
        bos.close();
        bis.close();


        //字符缓冲流 读
        BufferedReader br = new BufferedReader(new FileReader("file.txt"));
        String line;
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }
        br.close();

        //字符缓冲流 写
        BufferedWriter bw = new BufferedWriter(new FileWriter("file.txt",true));
        bw.write("hello world");
        bw.newLine();
        bw.write("换一行文字试试");
        bw.close();
    }
}
