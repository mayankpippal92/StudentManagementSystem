package com.studentmanagementsystem.model;

public class Student {

    private int rollNum;
    private String name;
    private String collegeName;
    private String city;
    private double percentage;

    // Default Constructor (must be public)
    public Student() {
    }

    // Constructor without roll number (for insert)
    public Student(String name, String collegeName, String city, double percentage) {
        this.name = name;
        this.collegeName = collegeName;
        this.city = city;
        this.percentage = percentage;
    }

    // Constructor with roll number (for fetching from DB)
    public Student(int rollNum, String name, String collegeName, String city, double percentage) {
        this.rollNum = rollNum;
        this.name = name;
        this.collegeName = collegeName;
        this.city = city;
        this.percentage = percentage;
    }

    public int getRollNum() {
        return rollNum;
    }

    public void setRollNum(int rollNum) {
        this.rollNum = rollNum;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCollegeName() {
        return collegeName;
    }

    public void setCollegeName(String collegeName) {
        this.collegeName = collegeName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public double getPercentage() {
        return percentage;
    }

    public void setPercentage(double percentage) {
        this.percentage = percentage;
    }

    @Override
    public String toString() {
        return String.format(
                "Roll No: %d | Name: %s | College: %s | City: %s | Percentage: %.2f",
                rollNum, name, collegeName, city, percentage
        );
    }
}
