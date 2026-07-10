package com.jdbc.service;

import com.jdbc.dto.StudentDTO;

public interface StudentService {
    void saveStudent(StudentDTO studentDTO);

    StudentDTO findStudent(int studentid);

    void updateCourseDetail(int studentid, String courseName);

    void deleteStudent(int studentid);
}
