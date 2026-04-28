package com.tictactoe.model;

public class User {
    private String userId;
    private String name;
    private int age;
    private String place;

    public User(String userId, String name, int age, String place) {
        this.userId = userId;
        this.name = name;
        this.age = age;
        this.place = place;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getPlace() {
        return place;
    }

    public void setPlace(String place) {
        this.place = place;
    }
}
