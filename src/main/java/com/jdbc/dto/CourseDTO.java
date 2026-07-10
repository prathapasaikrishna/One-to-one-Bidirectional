package com.jdbc.dto;

import com.jdbc.enums.CourseType;
import com.jdbc.enums.Grade;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CourseDTO {

    private int courseId;
    private String courseName;
    private LocalDate enrollmentDate;
    private CourseType courseType;
    private Grade grade;
}
