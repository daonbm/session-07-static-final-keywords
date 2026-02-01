package com.re.primitive;

public class Student {
    int age;
    double score;
    char level;
    boolean isPassed;

    public static void main(String[] args) {
        Student alice = new Student();
        System.out.println(alice.age); // 0
        System.out.println(alice.score); // 0.0
        System.out.println(alice.level); // '\u0000'
        System.out.println(alice.isPassed); // false

        System.out.println(alice.calculateSumAB());
    }

    public int calculateSumAB() {
        int a = 1;
        int b = 1;
        return a + b;
    }
}
