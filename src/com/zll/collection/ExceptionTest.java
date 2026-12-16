package com.zll.collection;

public class ExceptionTest {
    static void main() {
        /*
        * Exception 处理异常
        * 1.编译时异常：编译阶段就要处理的异常 (如：日期格式解析异常)
        * 2.运行时异常：RuntimeException及其子类，运行阶段才处理的异常 (如：数组越界异常)
        *
        * 处理异常
        * 1.jvm虚拟机自动抛出异常，程序停止运行
        * 2.自己处理异常: try...catch...finally
        *    a.try中没有异常，则catch不执行；
        *    b.try中出现多个异常，则catch中也应多个catch块，分别处理不同异常，也可用|将多个合并在一个catch，
        *      父类异常在后，子类异常在前；
        *    c.如果try中遇到的异常在catch中没有捕获，那么catch就相当于白写了，会只走jvm自动抛出异常的流程；
        *    d.如果try中遇到异常，那么会直接执行对应的catch，不会执行try的后续代码了，如果对应的catch没处理，那么依旧交给jvm
        * 3.抛出异常：
        *    public void fn() throws ArrayIndexOutOfBoundsException,NullPointerException {}编译时写在方法后
        *    throw new Exception() 表示抛出一个异常对象
        *
        * 异常常见的方法，在catch用e调用
        * 1.getMessage()：返回异常的描述信息，通常在日志中记录异常信息时，会调用此方法
        * 2.toString()：返回异常的全类名+异常描述信息
        * 3.printStackTrace()：最常用，打印异常的全类名+异常描述信息，默认将异常信息打印在控制台
        *
        * 自定义异常：
        * 1.创建一个类继承Exception（编译时）或RuntimeException（运行时）类
        * 2.重写无参构造方法和带参构造方法
        * */

        try {
            int[] arr = {1, 2, 3};
            System.out.println(arr[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            e.printStackTrace();
        }
        System.out.println("继续执行");

        //捕获抛出异常
        //求最大值的方法调用
        try {
            int[] arr = new int[0];
            int max = getMax(arr);
            System.out.println(max);
        } catch (MyException | NullPointerException e) {
            e.printStackTrace();
        }
    }

    //应用抛出异常
    public static int getMax(int[] arr) throws MyException, NullPointerException {
        if(arr == null){
            throw new NullPointerException("数组为null");
        }
        if (arr.length == 0) {
            throw new MyException("数组长度为0");
        }
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }
}

//自定义异常
class MyException extends RuntimeException {
    public MyException() {
    }
    public MyException(String message) {
        super(message);
    }
}
