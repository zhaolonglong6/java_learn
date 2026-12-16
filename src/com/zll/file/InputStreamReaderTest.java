package com.zll.file;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class InputStreamReaderTest {
    static void main() throws IOException {
        /*
         * 转化流：InputStreamReader和OutputStreamWriter，属于字符流，父类为Reader和Writer
         * 作用：将字节流转换为字符流，可以指定编码方式
         * 子类FileReader和FileWriter，用于文件的读写，可以指定编码方式
         *
         * 主要它可以让字节流使用字符流的读行方法
         * 如下：new BufferedReader(new InputStreamReader(new FileInputStream("file.txt"), StandardCharsets.UTF_8))
         * */

        //字节转字符流 读 老方法
        //InputStreamReader isr = new InputStreamReader(new FileInputStream("file.txt"), StandardCharsets.UTF_8);
        //int b;
        //while ((b = isr.read()) != -1) {
        //    System.out.print((char) b);
        //}
        //isr.close();

        //字符转字节流 写 老方法
        //OutputStreamWriter osw = new OutputStreamWriter(new FileOutputStream("file复制.txt", true), StandardCharsets.UTF_8);
        //osw.write("hello world");
        //osw.close();

        //字符转字节流 读 新方法
        FileReader fr = new FileReader("file.txt", StandardCharsets.UTF_8);
        int c;
        while ((c = fr.read()) != -1) {
            System.out.print((char) c);
        }
        fr.close();

        //字符转字节流 写 新方法
        FileWriter fw = new FileWriter("file复制.txt", StandardCharsets.UTF_8);
        fw.write("hello world");
        fw.close();

        //还有就是这玩意可以让字节流使用字符缓冲流的读行方法
        BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream("file.txt"), StandardCharsets.UTF_8));
        br.readLine();
        br.close();
    }
}
