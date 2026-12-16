package com.zll.collection;

import java.io.*;
import java.util.Properties;

public class PropertiesTest {
    static void main() throws IOException {
        /*
        * Properties 是Hashtable的子类，用于处理属性文件，Hashtable是Map的实现类
        * 特有方法：
        *   读：load(InputStream in)：从输入流中加载属性
        *   写：store(OutputStream out, String comments)：将属性保存到输出流，comments为注释
        *
        * */

        Properties prop = new Properties();
        prop.put("aaa","111");
        prop.put("bbb","222");
        prop.put("ccc","333");
        prop.setProperty("ddd","444");

        FileOutputStream fos = new FileOutputStream("properties.txt");
        //字节流写入属性文件
        prop.store(fos, "This is a FileOutputStream comment");
        fos.close();
        //字符流写入属性文件
        FileWriter fw = new FileWriter("properties.txt");
        prop.store(fw, "This is a FileWriter comment");
        fw.close();

        //读 属性文件
        Properties p = new Properties();
        //FileInputStream fis = new FileInputStream("properties.txt");
        FileReader fr = new FileReader("properties.txt");
        //p.load(fis);
        p.load(fr);
        System.out.println(p);
        //fis.close();
        fr.close();
    }
}
