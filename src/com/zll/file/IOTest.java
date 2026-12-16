package com.zll.file;

public class IOTest {
    static void main() {
        /*
        * 什么是IO流？IO流是用于处理程序输入和输出的类
        * IO流分为字节流和字符流，字节流处理所有类型数据，字符流处理字符数据
        *   字节流：InputStream，OutputStream
        *   字符流：Reader，Writer
        * 上面的4个类都是抽象类，不能直接使用，需要使用其子类，例如FileInputStream，FileOutputStream，FileReader，FileWriter
        * IO流的应用场景：
        *   1.文件复制
        *   2.文件上传
        *   3.文件下载
        *   4.文件修改
        *   5.文件删除
        *   6.文件重命名
        *   7.文件内容查询
        *   8.文件内容替换
        *   9.文件内容统计
        *   10.文件内容排序
        *
        *
        * 注意：什么时候用就什么时候创建流，什么时候不用就什么时候关闭流
        * 因为创建输出流时，如果目标文件已经存在，底层通常会将其截断为 0 字节（也就是把原有内容清空）；如果文件不存在，则会新建一个空文件。
        * 所以操作文件要小心，避免覆盖重要数据。
        * */
    }
}
