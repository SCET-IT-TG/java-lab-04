package com.scet;

public class Student implements Comparable<Student> {
    private final String name;
    private final int marks;

    public Student(String name, int marks) { this.name = name; this.marks = marks; }
    public String getName() { return name; }
    public int getMarks() { return marks; }

    @Override
    public int compareTo(Student other) {
        // TODO: Compare by marks ascending
        return 0;
    }
}
