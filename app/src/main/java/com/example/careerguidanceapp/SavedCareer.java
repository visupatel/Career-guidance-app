package com.example.careerguidanceapp;

public class SavedCareer {
    private String title;
    private String company;
    private String description;
    private String salary;
    private String type;
    private String link;

    public SavedCareer(String title, String company, String description, String salary, String type, String link) {
        this.title = title;
        this.company = company;
        this.description = description;
        this.salary = salary;
        this.type = type;
        this.link = link;
    }

    public String getTitle() { return title; }
    public String getCompany() { return company; }
    public String getDescription() { return description; }
    public String getSalary() { return salary; }
    public String getType() { return type; }
    public String getLink() { return link; }
}
