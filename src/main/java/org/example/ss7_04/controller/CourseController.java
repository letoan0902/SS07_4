package org.example.ss7_04.controller;

import org.example.ss7_04.service.CourseService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/{id}")
    public String getCourse(@PathVariable Long id) {
        return courseService.findCourseById(id);
    }

    @GetMapping("/lesson/{name}")
    public String getLesson(@PathVariable String name) {
        return courseService.findLessonByName(name);
    }
}
