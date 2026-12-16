package com.zll;

import java.util.Scanner;

public class Variable {
     static void main() {
        // 基本数据类型4类8种：byte/short/int/long，float/double，char，boolean
        // double>float>long>int>short>byte
        // long后面要加 L  float后面要加 F
        byte b1 = 10; // -128 ~ 127
        short s1 = 10; // -32768 ~ 32767
        int i1 = 10; // -2147483648 ~ 2147483647
        long l1 = 10L; // -9223372036854775808 ~ 9223372036854775807

        double b = 10.0;
        float c = 10.0F;

        char a = 'A'; // 单个字符
        boolean d = true;

        System.out.println(a + " " + b + " " + c + " " + d);

//        键盘录入
        Scanner scanner = new Scanner(System.in);
//        整数
        int num1 = scanner.nextInt();
        System.out.println("输入的整数是：" + num1);
//        小数
        double num2 = scanner.nextDouble();
        System.out.println("输入的小数是：" + num2);
//        字符串
        String ch = scanner.next();
        System.out.println("输入的字符是：" + ch);
    }
}
