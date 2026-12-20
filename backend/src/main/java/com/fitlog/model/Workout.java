package com.fitlog.model;

public class Workout {
    private Long id;
    private String title;
    private String date;
    private String userName;

    public Workout() {
    }

    public Workout(Long id, String title, String date, String userName) {
        this.id = id;
        this.title = title;
        this.date = date;
        this.userName = userName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
}
