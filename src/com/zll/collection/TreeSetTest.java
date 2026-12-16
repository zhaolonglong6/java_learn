package com.zll.collection;

import java.util.Comparator;
import java.util.Objects;
import java.util.TreeSet;

public class TreeSetTest {
    public static void main(String[] args) {
        /*
        * TreeSet是Set接口的实现类，底层基于红黑树实现，增删改查性能较好
        * 自定义排序规则：
        *   1. javabean类实现Comparable接口，重写compareTo()方法，指定比较规则,Integer\String内部已经实现了Comparable接口
        *   2. 创建TreeSet对象时，传入一个Comparator比较器对象，重写compare()方法，指定比较规则
        *
        * 方法返回值的特点：
        *   如果返回0，表示元素已存在，舍弃
        *   如果返回正数，表示元素是大的，根据红黑树的规则，元素会插入到右边
        *   如果返回负数，表示元素是小的，根据红黑树的规则，元素会插入到左边
        * */

        TreeSet<Integer> ts = new TreeSet<>();
        ts.add(10);
        ts.add(20);
        ts.add(15);
        ts.add(30);
        System.out.println(ts);

        TreeSet<String> ts2 = new TreeSet<>();
        ts2.add("banana");
        ts2.add("apple");
        ts2.add("cherry");
        System.out.println(ts2);

        Person p1 = new Person("zhangsan", 18);
        Person p2 = new Person("lisi", 25);
        Person p3 = new Person("wangwu", 20);

        // 方式1
        TreeSet<Person> treeSet = new TreeSet<>();
        treeSet.add(p1);
        treeSet.add(p2);
        treeSet.add(p3);

        System.out.println(treeSet);

        Person2 p21 = new Person2("zhangsan", 30);
        Person2 p22 = new Person2("lisi", 11);
        Person2 p33 = new Person2("wangwu", 15);

        // 方式2
        TreeSet<Person2> treeSet2 = new TreeSet<>(new Comparator<Person2>() {
            @Override
            public int compare(Person2 o1, Person2 o2) {
                return o1.getAge() - o2.getAge();
            }
        });
        //Comparator为函数式接口，可以使用lambda表达式简化
        TreeSet<Person2> treeSet3 = new TreeSet<>((o1, o2) -> o1.getAge() - o2.getAge());

        treeSet2.add(p21);
        treeSet2.add(p22);
        treeSet2.add(p33);

        treeSet3.add(p21);
        treeSet3.add(p22);
        treeSet3.add(p33);

        System.out.println(treeSet2);
        System.out.println(treeSet3);
    }
}

class Person implements Comparable<Person> {
    private String name;
    private int age;

    public Person() {
    }

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return age == person.age && Objects.equals(name, person.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    @Override
    public int compareTo(Person o) {
        return this.age - o.age;
    }
}

class Person2 {
    private String name;
    private int age;

    public Person2() {
    }

    public Person2(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Person2 person = (Person2) o;
        return age == person.age && Objects.equals(name, person.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
