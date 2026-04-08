package com.example.coursescheduler_backend.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "courses")
public class Course {

    @Id
    private String id;

    private String name;
    private String faculty;
    private List<String> days;
    private String time;
    private int credits;
    private String room;

    public Course() {}

    public Course(String id, String name, String faculty, List<String> days, String time, int credits, String room) {
        this.id = id;
        this.name = name;
        this.faculty = faculty;
        this.days = days;
        this.time = time;
        this.credits = credits;
        this.room = room;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getFaculty() { return faculty; }
    public void setFaculty(String faculty) { this.faculty = faculty; }

    public List<String> getDays() { return days; }
    public void setDays(List<String> days) { this.days = days; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public int getCredits() { return credits; }
    public void setCredits(int credits) { this.credits = credits; }

    public String getRoom() { return room; }
    public void setRoom(String room) { this.room = room; }
}
