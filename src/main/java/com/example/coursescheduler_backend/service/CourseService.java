package com.example.coursescheduler_backend.service;

import com.example.coursescheduler_backend.model.Course;
import com.example.coursescheduler_backend.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Optional<Course> getCourseById(String id) {
        return courseRepository.findById(id);
    }

    public Course addCourse(Course course) {
        // Server-side clash detection
        List<Course> allCourses = courseRepository.findAll();
        boolean clash = allCourses.stream().anyMatch(existing ->
                existing.getTime().equals(course.getTime()) &&
                existing.getDays().stream().anyMatch(day -> course.getDays().contains(day))
        );
        if (clash) {
            throw new RuntimeException("Time clash detected! Another course already exists at this slot.");
        }
        return courseRepository.save(course);
    }

    public Course updateCourse(String id, Course course) {
        course.setId(id);
        return courseRepository.save(course);
    }

    public void deleteCourse(String id) {
        courseRepository.deleteById(id);
    }
}
