package com.example.coursescheduler_backend.repository;

import com.example.coursescheduler_backend.model.Course;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface CourseRepository extends MongoRepository<Course, String> {
    List<Course> findByTimeAndDaysIn(String time, List<String> days);
}
