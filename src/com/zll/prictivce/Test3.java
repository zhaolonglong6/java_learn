package com.zll.prictivce;

import java.util.*;

public class Test3 {
    static void main() {
        /*
        * N个学生点名，被点到的下次不能再点，全点完后就进行下一轮点名
        * */
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "张三", "李四", "王五", "赵六", "孙七", "周八", "吴九", "郑十");
        //ArrayList<String> list2 = new ArrayList<>();
        //list2.addAll(list);
        Set<String> set = new LinkedHashSet<>();
        Random r = new Random();
        for (int i = 0; i < 8; i++) {
            System.out.println("第" + (i + 1) + "轮点名:");
            //while (!list2.isEmpty()) {
            //    int index = r.nextInt(list2.size());
            //    System.out.println(list2.get(index));
            //    list2.remove(index);
            //}
            //list2.addAll(list);
            while (set.size() < list.size()){
                int index = r.nextInt(list.size());
                if(set.contains(list.get(index))){
                    continue;
                }
                set.add(list.get(index));
                System.out.println(set);
            }
        }

    }
}
