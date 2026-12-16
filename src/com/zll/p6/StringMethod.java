package com.zll.p6;

public class StringMethod {
    static void main() {
        String origin = "hello";
        //1.比较字符严格相等equals()
        String s = new String("hello");
        String w = new String(new char[]{'1','2'});

        System.out.println(origin == s);//false
        System.out.println(origin.equals(s));//true

        //2.大小写忽略,比较相等equalsIgnoreCase()
        String s2 = "Hello";
        System.out.println(origin.equalsIgnoreCase(s2));//true

        //3.根据索引获取单个字符char charAt()
        System.out.println(origin.charAt(1));//e

        //4.字符串长度int length()
        System.out.println(origin.length());//5

        //5.字符串截取String substring(),2个参数,左闭右开；1个参数，从索引参数开始截取到字符串末尾
        System.out.println(origin.substring(1));//ello
        System.out.println(origin.substring(1, 3));//el

        //6.字符串替换String replace() 参数char
        System.out.println(origin.replace('l', 'w'));//hewwo

        //7.字符串包含关系判断boolean  contains() 参数String
        System.out.println(origin.contains("ll"));//true

        //8.是否开头boolean startsWith() 参数String
        System.out.println(origin.startsWith("he"));//true

        //9.是否结尾boolean endsWith() 参数String
        System.out.println(origin.endsWith("lo"));//true

        //10.indexOf() 参数很多，从前往后找到就返回索引，找不到返回-1
        System.out.println(origin.indexOf("ll"));//2
        System.out.println(origin.indexOf("ll", 3));//-1
        System.out.println(origin.indexOf('l', 3));//3

        //11.lastIndexOf() 参数很多，从后往前找到就返回索引，找不到返回-1
        System.out.println(origin.lastIndexOf("h"));//0

        //12.是否为空boolean isEmpty()
        System.out.println(origin.isEmpty());//false

        //13.转成字符数组char[] toCharArray()
        System.out.println(origin.toCharArray()); // [h, e, l, l, o]
        System.out.println(origin.toCharArray()[0]);//h

        //14.大小写转换String toUpperCase() String toLowerCase()
        System.out.println(origin.toUpperCase());//HELLO
        System.out.println(origin.toLowerCase());//hello

        //15.去除字符串两端空格String trim()
        System.out.println(origin.trim());//hello

    }
}
