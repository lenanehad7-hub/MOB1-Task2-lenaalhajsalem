package com.example.courseslistapp;

import java.util.Arrays;
import java.util.List;

public class DataSource {
    public static List<Course> getCourses() {
        return Arrays.asList(
            new Course(R.string.course_architecture, 58, R.drawable.image_architecture),
            new Course(R.string.course_crafts, 121, R.drawable.image_crafts),
            new Course(R.string.course_business, 78, R.drawable.image_business),
            new Course(R.string.course_culinary, 118, R.drawable.image_culinary),
            new Course(R.string.course_design, 421, R.drawable.image_design),
            new Course(R.string.course_ecology, 28, R.drawable.image_ecology),
            new Course(R.string.course_engineering, 67, R.drawable.image_engineering),
            new Course(R.string.course_fashion, 92, R.drawable.image_fashion),
            new Course(R.string.course_film, 165, R.drawable.image_film),
            new Course(R.string.course_gaming, 37, R.drawable.image_gaming),
            new Course(R.string.course_geology, 29, R.drawable.image_geology),
            new Course(R.string.course_history, 189, R.drawable.image_history),
            new Course(R.string.course_journalism, 64, R.drawable.image_journalism),
            new Course(R.string.course_law, 22, R.drawable.image_law),
            new Course(R.string.course_lifestyle, 305, R.drawable.image_lifestyle),
            new Course(R.string.course_music, 212, R.drawable.image_music),
            new Course(R.string.course_painting, 172, R.drawable.image_painting),
            new Course(R.string.course_photography, 321, R.drawable.image_photography),
            new Course(R.string.course_physics, 41, R.drawable.image_physics),
            new Course(R.string.course_tech, 118, R.drawable.image_tech)
        );
    }
}
