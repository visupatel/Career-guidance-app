package com.example.careerguidanceapp;

public class JobModel {
    private String title;
    private String company;
    private String location;
    private String applyLink;
    private String jobType;
    private String salary;

    public JobModel(String title, String company, String location, String applyLink, String jobType, String salary) {
        this.title = title;
        this.company = company;
        this.location = location;
        this.applyLink = applyLink;
        this.jobType = jobType;
        this.salary = salary;
    }

    public String getTitle() { return title; }
    public String getCompany() { return company; }
    public String getLocation() { return location; }
    public String getApplyLink() { return applyLink; }
    public String getJobType() { return jobType; }
    public String getSalary() { return salary; }
}
