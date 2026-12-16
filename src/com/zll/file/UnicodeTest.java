package com.zll.file;

import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public class UnicodeTest {
    static void main() throws UnsupportedEncodingException {
        /*
        * 计算机存储都是2进制存储
        * 最小的存储单位是1个字节，1个字节等于8个二进制位，也就是8个bit
        * 1个字节可以表示256个不同的值，0-255，即2^8
        * ASCII字符集，美国标准信息交换码，共128个字符，每个字符占1个字节
        * Windows简体中文使用GBK字符集，完全兼容ASCII，一个英文占1个字节，二进制第一位是0，一个中文占2个字节，二进制第一位是1
        * Unicode字符集，国际标准字符集：
        *   编码格式UTF-32，每个字符占4个字节，定长
        *   编码格式UTF-16，每个字符占2~4个字节
        *   编码格式UTF-8，每个字符占1~4个字节
        * 默认常用字符集UTF-8：1个英文占1个字节，1个中文占3个字节
        * 避免乱码产生：不使用字节流读取，使用字符流读取；编码和解码使用的字符集和编码格式要一致
        *
        * 编码与解码：
        *   编码：将字符转换为字节的过程
        *      public byte[] getBytes()方法：将字符串转换为字节数组，使用平台的默认字符集进行编码
        *      public byte[] getBytes(String charsetName)方法：将字符串转换为字节数组，使用指定的字符集进行编码
        *   解码：将字节转换为字符的过程
        *      String(byte[] bytes)方法：将字节数组转换为字符串，使用平台的默认字符集进行解码
        *      String(byte[] bytes, String charsetName)方法：将字节数组转换为字符串，使用指定的字符集进行解码
        * */

        //空参
        String str = "你好";
        byte[] bytes = str.getBytes();
        System.out.println(Arrays.toString(bytes));
        String str2 = new String(bytes);
        System.out.println(str2);

        //指定参数
        byte[] bytes2 = str.getBytes("GBK");
        System.out.println(Arrays.toString(bytes2));
        System.out.println(new String(bytes2, StandardCharsets.UTF_16));
        System.out.println(new String(bytes2, StandardCharsets.UTF_8));
        System.out.println(new String(bytes2, "GBK"));
    }
}
