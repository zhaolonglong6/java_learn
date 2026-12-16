package com.zll.file;

import java.io.File;
import java.util.Arrays;

public class FileTest {
    static void main() {
        /*
        * File 文件或目录的路径（可以指向已存在的路径，也可以指向尚不存在的路径）
        * 1. 创建File对象，有3个构造方法：
        *   File(String pathname)
        *   File(String parent, String child)
        *   File(File parent, String child)
        * 2. 方法：
        *   public boolean exists() 判断文件或目录是否存在
        *   public boolean isFile() 判断是否是文件
        *   public boolean isDirectory() 判断是否是目录
        *
        *   public String getAbsolutePath() 获取绝对路径
        *   public String getPath() 返回文件定义时使用的路径
        *   public String getName() 获取文件或目录名称
        *   public long length() 获取文件大小，字节为单位
        *   public long lastModified() 获取文件最后修改时间，毫秒为单位
        *
        *   public boolean createNewFile() 创建新文件
        *   public boolean mkdir() 创建目录，不常用
        *   public boolean mkdirs() 创建多级目录
        *   public boolean delete() 删除文件或目录
        *
        *   public File[] listFiles() 获取文件或目录的数组
        *
        *   了解：
        *   public File[] listFiles(FileFilter filter) 获取文件或目录的数组
        *   public File[] listFiles(FilenameFilter filter) 获取文件或目录的数组
        *   public String[] list(FilenameFilter filter) 获取文件或目录的名称数组
        *   public String[] list() 获取文件或目录的 名字 数组
        *   public static File[] listRoots() 获取根目录、盘符-有几个盘
        * */

        System.out.println("---------构造方法---------");

        File file = new File("D:\\testCode\\java_test\\src\\com\\zll\\collection\\MapTest.java");
        System.out.println(file);

        File file2 = new File("java_test\\src\\com\\zll\\collection", "MapTest.java");
        System.out.println(file2);

        File file3 = new File("D:\\testCode\\java_test\\src\\com\\zll\\collection");
        File file4 = new File(file3, "MapTest.java");
        System.out.println(file4);

        System.out.println("---------方法---------");

        //文件是否存在
        System.out.println(file2.exists());//false
        //是否是文件
        System.out.println(file.isFile());
        //是否是目录
        System.out.println(file.isDirectory());
        //获取绝对路径
        System.out.println(file.getAbsolutePath());
        //获取定义时路径
        System.out.println(file2.getPath());
        //获取文件或目录名称
        System.out.println(file.getName());
        System.out.println(file3.getName());
        //获取文件大小(只能获取文件的长度)
        System.out.println(file.length());
        //获取最后修改时间
        System.out.println(file.lastModified());

        System.out.println("---------创建文件---------");

        try {
            //创建新文件
            //文件如果存在则返回false，如果不存在则创建空文件并返回true
            //若父级目录不存在，则抛出IOException
            //该方法创建的一定是文件，没有后缀则为无后缀文件
            File file5 = new File("D:\\testCode\\java_test\\aaa.txt");
            System.out.println(file5.createNewFile());
        } catch (Exception e) {
            e.printStackTrace();
        }

        //创建单层目录，无法创建多层目录
        //windows中路径唯一，即不能创建同名目录或文件（无后缀文件和目录名冲突）
        File file6 = new File("D:\\testCode\\java_test\\aaa");
        System.out.println(file6.mkdir());

        //创建目录，既可以创建单级目录，也可以创建多级目录
        File file7 = new File("D:\\testCode\\java_test\\bbb\\ccc");
        System.out.println(file7.mkdirs());

        //删除，当删除目录时，若目录下有东西则删不掉、
        //删除的不会进回收站
        System.out.println(file6.delete());

        File file8 = new File("D:\\testCode\\java_test\\bbb");
        System.out.println(file8.delete());

        //获取某个目录下的目录或文件
        //调用者路径不存在返回null，调用者是文件则返回null
        //空文件夹返回长度为0的数组
        //不能访问有权限的文件夹、可以返回隐藏文件
        File file9 = new File("D:\\testCode\\java_test");
        File[] f = file9.listFiles();
        System.out.println(Arrays.toString(f));
    }

}
