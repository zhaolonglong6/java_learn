package com.zll.file;

import java.io.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class ZipOutputStreamTest {
    static void main() throws IOException {
        /*
         * 压缩流：ZipOutputStream
         * 本质：就是把文件或者文件夹看成ZipEntry对象，然后写入到.zip文件中。
         * 压缩文件和文件夹是不一样的：
         *   文件：直接压缩
         *   文件夹：需要将文件夹中的文件逐个压缩，创建文件夹
         *
         * 文件压缩步骤：
         * 1.创建一个File对象，表示要压缩的文件
         * 2.创建一个File对象，表示压缩后放哪
         * 3.创建一个ZipOutputStream对象，关联压缩包
         * 4.创建ZipEntry对象，表示压缩包里面的文件或者文件夹
         *   new ZipEntry的参数是路径，表示压缩包内的目录结构
         *   new ZipEntry("path/to/file.txt")表示压缩包内的目录结构是path下的to下的file.txt
         * 5.把ZipEntry对象放到压缩包中，这样就把压缩包内的目录结构完成了
         * 6.把原本的文件内容写入到压缩包中，完成压缩
         * 7.关闭压缩包、关闭流
         * */

        //压缩单个文件方法
        File origin = new File("person.txt");
        File compress = new File("D:\\testCode\\java_test");
        //compressOneFile(origin, compress);

        //压缩文件夹方法
        //原目录
        File dir = new File("ziptest");
        //新目录放在同级目录下
        File newDir = dir.getAbsoluteFile().getParentFile();
        File dest = new File(newDir, "ziptest.zip");
        ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(dest));
        compressDir(dir, zos, dir.getName());
        zos.close();
    }

    //压缩方法
    public static void compressOneFile(File f1, File f2) throws IOException {
        //创建一个ZipOutputStream对象，关联压缩包
        ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(new File(f2, "person.zip")));
        //创建一个ZipEntry对象，表示压缩包里面的文件或者文件夹
        ZipEntry entry = new ZipEntry(f1.getName());
        //把ZipEntry对象放到压缩包中，这样就把压缩包内的目录结构完成了
        zos.putNextEntry(entry);
        //创建一个FileInputStream对象，读取要压缩的文件
        FileInputStream fis = new FileInputStream(f1);
        byte[] bytes = new byte[1024];
        int len;
        while ((len = fis.read(bytes)) != -1) {
            zos.write(bytes, 0, len);
        }
        zos.closeEntry();
        fis.close();
        zos.close();
    }

    //压缩文件夹方法
    public static void compressDir(File dir, ZipOutputStream zos, String name) throws IOException {
        File[] files = dir.listFiles();
        for (File file : files) {
            if (file.isFile()) {
                //是文件
                ZipEntry entry = new ZipEntry(name + "\\" + file.getName());
                zos.putNextEntry(entry);
                FileInputStream fis = new FileInputStream(file);
                int b;
                while ((b = fis.read()) != -1) {
                    zos.write(b);
                }
                fis.close();
                zos.closeEntry();
            } else {
                //是文件夹
                compressDir(file, zos, name + "\\" + file.getName());
            }
        }
    }
}
