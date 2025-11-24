package com.example.musicapplication.authentication;

public class User {
    private String userId;
    private String username;
    private String email;
    private int progress;
    private int totalExercises;
    private int accuracy;

    // Обязательный пустой конструктор для Firebase
    public User() {
    }

    public User(String userId, String username, String email, int progress, int totalExercises, int accuracy) {
        this.userId = userId;
        this.username = username;
        this.email = email;
        this.progress = progress;
        this.totalExercises = totalExercises;
        this.accuracy = accuracy;
        
    }

    // Геттеры и сеттеры
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }



}