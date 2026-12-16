package com.zll.p6;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegTest {
    static void main() {
        /*
        * 正则常用的3个方法：
        * split()：分割，返回String[]
        * replaceAll()：替换
        * matches()：全部匹配
        *
        * 贪婪匹配：匹配最多 *
        * 非贪婪匹配：匹配最少 *?
        *
        * Pattern：编译后的正则表达式对象
        * Matcher：匹配器对象，用于执行匹配操作
        *   Pattern.compile(regex)：编译规则。
            pattern.matcher(text)：创建匹配器。
            matcher.find()：找下一个匹配片段。
            matcher.group()：拿到本次匹配到的内容。
        *
        * 匹配字符串有没有完全匹配：
        * Pattern.matches()
        * String.matches()
        * Pattern.compile().matcher().matches()
        *
        * */
        String c = "hello nice1";
        String[] arr = c.split(" ");
        String d = c.replaceAll("\\s+", "-");
        boolean e = c.matches("[a-z ]+");
        System.out.println(e);//true
        System.out.println(d);//hello-nice
        System.out.println(arr[0]);//hello

        String str = "abbbbbb";
        //贪婪匹配
        Pattern p = Pattern.compile("ab+");
        Matcher m = p.matcher(str);
        while (m.find()){
            System.out.println(m.group());
        }
        //非贪婪匹配
        Pattern p2 = Pattern.compile("ab+?");
        Matcher m2 = p2.matcher(str);
        while (m2.find()){
            System.out.println(m2.group());
        }
    }
}
