package com.zll.file;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class CopyFileTest {
    static void main() {
        /*
         * 文件拷贝：将一个文件的内容复制到另一个文件中，利用的就是一边读一边写
         *   1.创建字节输入流对象：FileInputStream fis = new FileInputStream("aaa.txt");
         *   2.创建字节输出流对象：FileOutputStream fos = new FileOutputStream("bbb.txt");
         *   3.读写数据：fis.read() + fos.write(b)
         *   4.关闭流：fis.close() + fos.close()，先开后关
         * */

        //单字节拷贝
        try(FileInputStream fis = new FileInputStream("aaa.txt");
            FileOutputStream fos = new FileOutputStream("bbb.txt")
        ) {
            int b;
            while ((b = fis.read()) != -1) {
                fos.write(b);
            }
        }catch (IOException e){
            e.printStackTrace();
        }

        //多字节拷贝
        try(FileInputStream fis = new FileInputStream("aaa.txt");
            FileOutputStream fos = new FileOutputStream("bbb.txt")
        ) {
            byte[] bytes = new byte[20];
            int len;
            while ((len = fis.read(bytes)) != -1) {
                fos.write(bytes, 0, len);
            }
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
