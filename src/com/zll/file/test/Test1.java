package com.zll.file.test;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Test1 {
    static void main() throws IOException {
        /*
        * 加密解密练习
        * 利用异或的性质(两边相同则为false，不同则为true，即相同为0，不同为1)
        * 当数字异或时，会把数字转换成二进制进行异或操作，此时对比两个数字的二进制表示，相同位置的二进制数相同则为0，不同则为1。
        * 异或同一个数字2次会将数字还原成原来的样子。如：10 ^ 5 ^ 5 = 10
        *
        * */
        //加密同级的 3.jpg
        FileInputStream fis = new FileInputStream("src\\com\\zll\\file\\test\\3.jpg");
        FileOutputStream fos = new FileOutputStream("src\\com\\zll\\file\\test\\3加密.jpg");
        int b;
        while ((b = fis.read()) != -1) {
            fos.write(b ^ 5);
        }
        fos.close();
        fis.close();

        //解密
        FileInputStream fis2 = new FileInputStream("src\\com\\zll\\file\\test\\3加密.jpg");
        FileOutputStream fos2 = new FileOutputStream("src\\com\\zll\\file\\test\\3解密.jpg");
        int b2;
        while ((b2 = fis2.read()) != -1) {
            fos2.write(b2 ^ 5);
        }
        fos2.close();
        fis2.close();
    }
}
