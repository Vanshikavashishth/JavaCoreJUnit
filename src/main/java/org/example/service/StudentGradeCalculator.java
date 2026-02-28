package org.example.service;

import java.util.ArrayList;
import java.util.List;

public class StudentGradeCalculator {

    private List<Integer> marks = new ArrayList<>();

    public void addMarks(int mark) {

        if (mark < 0)
            throw new IllegalArgumentException("Marks cannot be negative");

        marks.add(mark);
    }

    public double calculateAverage() {

        if (marks.isEmpty())
            throw new IllegalStateException("No marks added");

        return marks.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0);
    }

    public String getResult() {

        double avg = calculateAverage();

        return avg >= 40 ? "PASS" : "FAIL";
    }
}