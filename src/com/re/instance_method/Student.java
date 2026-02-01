package com.re.instance_method;

public class Student {
    private int id;
    private String name;
    private int age;

    public Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public static void main(String[] args) {
        Student alice = new Student(1, "Alice", 18);
        System.out.println(alice.displayInfo());
    }

    public String displayInfo() {
        return "Student{" +
                "id=" + id +
                ", name=" + name +
                ", age=" + age +
                '}';
    }
}
