package com.jdbc.service.impl;


import com.jdbc.dto.CourseDTO;
import com.jdbc.entity.Course;
import com.jdbc.entity.Student;
import com.jdbc.exceptions.DuplicateStudentException;
import com.jdbc.repository.CourseRepository;
import com.jdbc.repository.impl.CourseRepositoryImpl;
import com.jdbc.service.CourseService;
import com.jdbc.util.MapperUtil;

import java.util.Objects;


public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;

    public CourseServiceImpl() {
        this.courseRepository = new CourseRepositoryImpl();
    }


    @Override
    public void saveCourse(CourseDTO courseDTO) {

        Course course = MapperUtil.convertStudentDtoToEntityCourse(courseDTO);
        courseRepository.saveCourse(course);
        courseRepository.saveCourse(MapperUtil.convertStudentDtoToEntityCourse(courseDTO));
    }
}
