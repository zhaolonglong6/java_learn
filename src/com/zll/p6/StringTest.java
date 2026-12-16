package com.zll.p6;

public class StringTest {
    static void main() {
        //把一个字符串以8个为单位切割换行，不足8位的补0
        String str = "thisiwefrty";
        // 1.先截取，再拼0
        // 2.先拼0，再截取
        int lastRow = str.length() % 8;
        System.out.println(lastRow);
        str = str + "00000000".substring(0, 8-lastRow);
        System.out.println(str);
        //截取打印
        for (int i = 0; i < str.length(); i += 8) {
            System.out.println(str.substring(i, i + 8));;
        }
    }

}
