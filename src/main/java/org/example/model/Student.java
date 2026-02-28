package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class Student {

    private String name;
    private List<Integer> marks;

    public Student(String name) {
        this.name = name;
        this.marks = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Integer> getMarks() {
        return marks;
    }

    public void addMarks(int mark) {
        marks.add(mark);
    }
}