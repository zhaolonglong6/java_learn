package com.zll.p2;

public class Staff {
    private String name;
    private int no;
    private String salary;

    public Staff() {
    }

    public Staff(String name, int no, String salary) {
        this.name = name;
        this.no = no;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNo() {
        return no;
    }

    public void setNo(int no) {
        this.no = no;
    }

    public String getSalary() {
        return salary;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }

    public void doWork() {
        System.out.println("Staff is working...");
    }

    public void eat(){
        System.out.println("吃米饭...");
    }
}
