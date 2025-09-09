package com.example.careerguidanceapp;

public class Event {
    private String title;
    private String dateTime;
    private String organizer;
    private String description;
    private String link;

    public Event(String title, String dateTime, String organizer, String description, String link) {
        this.title = title;
        this.dateTime = dateTime;
        this.organizer = organizer;
        this.description = description;
        this.link = link;
    }

    public String getTitle() { return title; }
    public String getDateTime() { return dateTime; }
    public String getOrganizer() { return organizer; }
    public String getDescription() { return description; }
    public String getLink() { return link; }
}
