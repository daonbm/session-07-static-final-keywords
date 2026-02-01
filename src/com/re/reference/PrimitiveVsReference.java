package com.re.reference;

public class PrimitiveVsReference {

    public static void main(String[] args) {
        // Primitive Data Types
        int a = 3;
        int b = a;
        System.out.println(a); // 3
        System.out.println(b); // 3

        a = 5;
        System.out.println(a); // 5
        System.out.println(b); // 3

        // Reference Data Types
        Student studentA = new Student(1, "Alice", 18);
        Student studentB = studentA;
        System.out.println(studentA); // {id: 1, name: "Alice", age: 18}
        System.out.println(studentB); // {id: 1, name: "Alice", age: 18}

        studentA.name = "Bob";
        System.out.println(studentA); // {id: 1, name: "Bob", age: 18}
        System.out.println(studentB); // {id: 1, name: "Bob", age: 18}

    }
}
