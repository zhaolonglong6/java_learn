package com.zll.file;

import java.io.*;
import java.util.ArrayList;
import java.util.Objects;

public class ObjectStreamTest {
    /*
    * 序列化与反序列化流：
    * 是字节流，用于序列化和反序列化对象
    * 1.序列化流：将对象写入文件中  ObjectOutputStream
    *   方法：public final void writeObject()
    * 2.反序列化流：从文件中读取对象  ObjectInputStream
    *   方法：public final Object readObject()，Object类型可以强转
    *
    * 细节：
    * 1.使用序列化流写入对象时，需要对象的类必须实现Serializable接口，否则会抛出NotSerializableException
    * 2.序列化流写到文件的数据不能修改，一旦改了就读不出来了
    * 3.序列化后，再修改类文件，再使用反序列化流读取数据时，会抛出InvalidClassException
    *   所以需要给javabean类加个serialVersionUID，用于标识类的版本号,可用IDE自动生成
    * 4.如果一个对象的成员变量不想被序列化，那么需要该成员变量前加个transient关键字
    * */

    static void main() throws IOException, ClassNotFoundException {
        //序列化
        PersonTest person = new PersonTest("zhangsan", 18, "123456");
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("person.txt"));
        oos.writeObject(person);
        oos.close();

        //反序列化
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("person.txt"));
        PersonTest obj = (PersonTest) ois.readObject();
        System.out.println(obj);
        ois.close();

        //多个对象的序列化
        PersonTest person1 = new PersonTest("zhangsan", 18, "123456");
        PersonTest person2 = new PersonTest("lisi", 20, "654321");
        ArrayList<PersonTest> list = new ArrayList<>();
        list.add(person1);
        list.add(person2);
        ObjectOutputStream oos2 = new ObjectOutputStream(new FileOutputStream("person.txt"));
        oos2.writeObject(list);
        oos2.close();

        //多个对象的反序列化
        ObjectInputStream ois2 = new ObjectInputStream(new FileInputStream("person.txt"));
        ArrayList<PersonTest> list2 = (ArrayList<PersonTest>) ois2.readObject();
        System.out.println(list2);
        ois2.close();
    }
}

class PersonTest implements Serializable {
    @Serial
    private static final long serialVersionUID = 7400020257515547751L;

    private String name;
    private int age;
    private transient String password;

    public PersonTest() {
    }

    public PersonTest(String name, int age, String password) {
        this.name = name;
        this.age = age;
        this.password = password;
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
        PersonTest that = (PersonTest) o;
        return age == that.age && Objects.equals(name, that.name) && Objects.equals(password, that.password);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age, password);
    }

    @Override
    public String toString() {
        return "PersonTest{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", password='" + password + '\'' +
                '}';
    }
}
