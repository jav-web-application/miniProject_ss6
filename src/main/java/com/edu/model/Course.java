package com.edu.model;

public class Course {
    private String code;
    private String name;
    private String description;
    private String teacher;
    private int duration;
    private double fee;
    private boolean isFull;
    private int studentCount;
    private String startDate;

    public Course(String code, String name, String description, String teacher, int duration, double fee, boolean isFull, int studentCount, String startDate) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.teacher = teacher;
        this.duration = duration;
        this.fee = fee;
        this.isFull = isFull;
        this.studentCount = studentCount;
        this.startDate = startDate;
    }

    public Course(){
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTeacher() {
        return teacher;
    }

    public void setTeacher(String teacher) {
        this.teacher = teacher;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public double getFee() {
        return fee;
    }

    public void setFee(double fee) {
        this.fee = fee;
    }

    public boolean isFull() {
        return isFull;
    }

    public void setFull(boolean full) {
        isFull = full;
    }

    public int getStudentCount() {
        return studentCount;
    }

    public void setStudentCount(int studentCount) {
        this.studentCount = studentCount;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }
}
