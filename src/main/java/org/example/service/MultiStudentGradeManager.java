package org.example.service;

import java.util.HashMap;
import java.util.Map;

public class MultiStudentGradeManager {

    private Map<String, StudentGradeCalculator> students = new HashMap<>();

    public void addStudent(String name) {

        students.put(name, new StudentGradeCalculator());
    }

    public void addMarks(String name, int marks) {

        StudentGradeCalculator student = students.get(name);

        if (student == null)
            throw new IllegalArgumentException("Student not found");

        student.addMarks(marks);
    }

    public double calculateAverage(String name) {

        StudentGradeCalculator student = students.get(name);

        if (student == null)
            throw new IllegalArgumentException("Student not found");

        return student.calculateAverage();
    }

    public String getResult(String name) {

        StudentGradeCalculator student = students.get(name);

        if (student == null)
            throw new IllegalArgumentException("Student not found");

        return student.getResult();
    }

    public String getTopper() {

        return students.entrySet()
                .stream()
                .max((s1, s2) ->
                        Double.compare(
                                s1.getValue().calculateAverage(),
                                s2.getValue().calculateAverage()))
                .map(Map.Entry::getKey)
                .orElseThrow(() ->
                        new IllegalStateException("No students"));
    }
}