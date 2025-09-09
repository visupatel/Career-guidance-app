package com.example.careerguidanceapp;

public class InterviewTipModel {
    private String title;
    private String description;
    private String videoLink;  // <-- consistent name

    public InterviewTipModel(String title, String description, String videoLink) {
        this.title = title;
        this.description = description;
        this.videoLink = videoLink;
    }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getVideoLink() { return videoLink; }  // <-- fixed name
}
