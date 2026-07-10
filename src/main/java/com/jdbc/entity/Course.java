package com.jdbc.entity;

import com.jdbc.enums.CourseType;
import com.jdbc.enums.Grade;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;


@Entity
@Data
@Table(name = "course")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int courseId;

    @Column(nullable = false,name = "Course_Name")
    private String courseName;

    @Column(nullable = false,name = "Enrolled_Date")
    private LocalDate enrollmentDate;

    @Enumerated(value = EnumType.STRING)
    @Column(nullable = false,name = "Course_Type")
    private CourseType courseType;

    @Enumerated(value = EnumType.STRING)
    @Column(nullable = false,name = "Grade")
    private Grade grade;

    @OneToOne(mappedBy = "course")
    private Student student;

}
