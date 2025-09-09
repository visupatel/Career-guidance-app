package com.example.careerguidanceapp;

import java.util.List;

public class Skill {
    private String name;
    private String description;
    private List<String> youtubeVideoIds; // store multiple videos

    public Skill(String name, String description, List<String> youtubeVideoIds) {
        this.name = name;
        this.description = description;
        this.youtubeVideoIds = youtubeVideoIds;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public List<String> getYoutubeVideoIds() {
        return youtubeVideoIds;
    }
}
