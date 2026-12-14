
package com.example.gradecalculator;

public class GradeCalculator {

    public String calculateGrade(int marks) {

        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Invalid marks");
        }

        if (marks >= 90) {
            return "A";
        } else if (marks >= 80) {
            return "B";
        } else if (marks >= 70) {
            return "C";
        } else if (marks >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    public static void main(String[] args) {

        GradeCalculator calculator = new GradeCalculator();

        System.out.println("Grade: " + calculator.calculateGrade(95));
        System.out.println("Grade: " + calculator.calculateGrade(85));
        System.out.println("Grade: " + calculator.calculateGrade(45));
    }
}
