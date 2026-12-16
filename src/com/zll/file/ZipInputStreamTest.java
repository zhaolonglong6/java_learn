package com.zll.file;

import java.io.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class ZipInputStreamTest {
    static void main() throws IOException {
        /*
        * 解压缩流：ZipInputStream
        * 限制：只能解压缩.zip
        * ZipEntry：可以把一个 .zip 文件想象成一个装了很多小袋子的箱子，ZipEntry 就是每个小袋子上的“标签”
        * ZipEntry的成员方法：getName()名称、isDirectory()是否是目录
        * ZipInputStream的成员方法：
        *   getNextEntry() 获取下一个ZipEntry
        *   closeEntry() 关闭当前ZipEntry
        *
        * 解压缩步骤：
        * 1. 创建 ZipInputStream 对象（关联目标 .zip 文件的输入流）。
        * 2. 循环调用 zis.getNextEntry() 获取下一个 ZipEntry，直到返回 null（表示所有条目读取完毕）。
        * 3. 判断 entry 是否为目录：
        *       若是目录则创建对应文件夹并关闭当前条目；
        *       若是文件，确保父目录存在，再创建对应的 FileOutputStream 对象。
        * 4. 通过 zis.read(...) 读取当前 ZipEntry 的数据，并写入 FileOutputStream。
        * 5. 关闭当前 ZipEntry（zis.closeEntry()）以及当前文件的 FileOutputStream。
        * 6. 循环结束后，关闭 ZipInputStream。
        * */

        File file = new File("src\\com\\zll\\file\\ziptest.zip");
        File file1 = new File("src\\com\\zll\\file\\ziptest");
        file1.mkdirs();

        //创建 ZipInputStream 对象（关联目标 .zip 文件的输入流）
        ZipInputStream zis = new ZipInputStream(new FileInputStream(file));

        //循环调用 zis.getNextEntry() 获取下一个 ZipEntry，直到返回 null（表示所有条目读取完毕）。
        ZipEntry entry;
        while ((entry = zis.getNextEntry()) != null){
            System.out.println(entry);

            if(entry.isDirectory()){
                //若是目录则创建对应文件夹并关闭当前条目
                File dir = new File(file1, entry.getName());
                boolean mkdir = dir.mkdirs();
                if(mkdir){
                    System.out.println("创建文件夹：" + dir.getName());
                }
                zis.closeEntry();
            }else{
                //若是文件，则校验安全路径、确保父目录存在，再创建对应的 FileOutputStream 对象
                File file2 = new File(file1, entry.getName());
                FileOutputStream fos = new FileOutputStream(file2);
                int b;
                while ((b = zis.read()) != -1){
                    fos.write(b);
                }
                fos.close();
                zis.closeEntry();
            }
        }
        zis.close();
    }
}
