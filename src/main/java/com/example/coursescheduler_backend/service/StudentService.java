package com.example.coursescheduler_backend.service;

import com.example.coursescheduler_backend.model.User;
import com.example.coursescheduler_backend.model.Course;
import com.example.coursescheduler_backend.repository.UserRepository;
import com.example.coursescheduler_backend.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class StudentService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CourseRepository courseRepository;

    public List<Course> getRegisteredCourses(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return courseRepository.findAllById(user.getRegisteredCourseIds());
    }

    public String registerCourse(String email, String courseId) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Course newCourse = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        // Clash detection against already registered courses
        List<Course> registered = courseRepository.findAllById(user.getRegisteredCourseIds());
        boolean clash = registered.stream().anyMatch(c ->
                c.getTime().equals(newCourse.getTime()) &&
                c.getDays().stream().anyMatch(day -> newCourse.getDays().contains(day))
        );

        if (clash) {
            throw new RuntimeException("Time clash detected with an already registered course!");
        }

        if (user.getRegisteredCourseIds().contains(courseId)) {
            throw new RuntimeException("Already registered for this course.");
        }

        user.getRegisteredCourseIds().add(courseId);
        userRepository.save(user);
        return "Course registered successfully!";
    }

    public String unregisterCourse(String email, String courseId) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.getRegisteredCourseIds().remove(courseId);
        userRepository.save(user);
        return "Course unregistered successfully!";
    }
}
