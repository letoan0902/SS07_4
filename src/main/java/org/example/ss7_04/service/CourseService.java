package org.example.ss7_04.service;

import org.example.ss7_04.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class CourseService {

    private final Map<Long, String> courseDatabase = Map.of(
            1L, "Spring Boot Nâng Cao",
            2L, "React Cơ Bản",
            3L, "DevOps với Docker"
    );

    public String findCourseById(Long id) {
        String course = courseDatabase.get(id);
        if (course == null) {
            throw new ResourceNotFoundException("Không tìm thấy khóa học với ID: " + id);
        }
        return course;
    }

    public String findLessonByName(String name) {
        throw new ResourceNotFoundException("Không tìm thấy bài học: " + name);
    }
}
