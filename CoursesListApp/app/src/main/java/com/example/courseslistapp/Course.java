package com.example.courseslistapp;

public class Course {
    private final int nameResId;
    private final int courseCount;
    private final int imageResId;

    public Course(int nameResId, int courseCount, int imageResId) {
        this.nameResId = nameResId;
        this.courseCount = courseCount;
        this.imageResId = imageResId;
    }

    public int getNameResId() {
        return nameResId;
    }

    public int getCourseCount() {
        return courseCount;
    }

    public int getImageResId() {
        return imageResId;
    }
}
