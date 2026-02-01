package com.re.instance_variable;

public class Student {
    private int id;
    private int age;

    public Student(int id, int age) {
        this.id = id;
        this.age = age;
    }

    public static void main(String[] args) {
        Student alice = new Student(1, 18);
        Student bob = new Student(2, 19);
        System.out.println(alice);
        System.out.println(bob);
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", age=" + age +
                '}';
    }
}
