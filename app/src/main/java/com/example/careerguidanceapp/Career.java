package com.example.careerguidanceapp;

public class Career {
    private String title;
    private String description;
    private String skills;
    private String salary;
    private int imageResId;

    public Career(String title, String description, String skills, String salary, int imageResId) {
        this.title = title;
        this.description = description;
        this.skills = skills;
        this.salary = salary;
        this.imageResId = imageResId;
    }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getSkills() { return skills; }
    public String getSalary() { return salary; }
    public int getImageResId() { return imageResId; }
}
