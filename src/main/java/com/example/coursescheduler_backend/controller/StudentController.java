package com.example.coursescheduler_backend.controller;

import com.example.coursescheduler_backend.model.Course;
import com.example.coursescheduler_backend.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/student")
@CrossOrigin("*")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/my-courses")
    public List<Course> getRegisteredCourses(Authentication auth) {
        return studentService.getRegisteredCourses(auth.getName());
    }

    @PostMapping("/register/{courseId}")
    public ResponseEntity<?> registerCourse(Authentication auth, @PathVariable String courseId) {
        try {
            String msg = studentService.registerCourse(auth.getName(), courseId);
            return ResponseEntity.ok(Map.of("message", msg));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @DeleteMapping("/unregister/{courseId}")
    public ResponseEntity<?> unregisterCourse(Authentication auth, @PathVariable String courseId) {
        String msg = studentService.unregisterCourse(auth.getName(), courseId);
        return ResponseEntity.ok(Map.of("message", msg));
    }
}
