package com.asal.libraryapi;

public class Book {

    private int id;
    private String title;
    private String authorName;
    private boolean available;

    public Book() {
    }

    public Book(int id, String title, String authorName, boolean available) {
        this.id = id;
        this.title = title;
        this.authorName = authorName;
        this.available = available;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthorName() {
        return authorName;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}