package com.zll.p2;

public class Manager extends Staff {
    private String manageNum;

    public Manager() {

    }

    public Manager(String name, int no, String salary, String manageNum) {
        super(name, no, salary);
        this.manageNum = manageNum;
    }

    public String getManageNum() {
        return manageNum;
    }

    public void setManageNum(String manageNum) {
        this.manageNum = manageNum;
    }

    @Override
    public void doWork() {
        System.out.println("管理工作...");
    }
}
