/*package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Course;
import com.examly.springapp.repository.CourseRepo;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseRepo repo;

    @Override
    public Course addCourse(Course course) {
        return repo.save(course);
    }

    @Override
    public List<Course> getAllCourses() {
        return repo.findAll();
    }

    @Override
    public Optional<Course> getCourseById(Long id) {
        return repo.findById(id);   // ✅ FIXED (no orElse(null))
    }

    @Override
    public Course updateCourse(Long id, Course course) {
        course.setCourseId(id);
        return repo.save(course);
    }
}*/
package com.examly.springapp.service;

public class CourseServiceImpl {

    
}


