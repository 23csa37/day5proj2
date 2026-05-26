package com.day5proj2.models;

public class Bug {

    private int id;
    private String title;
    private String description;
    private String status;

    public Bug(int id, String title, String description, String status) {

        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }
}