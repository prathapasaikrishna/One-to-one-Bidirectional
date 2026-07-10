package com.jdbc.repository;

import com.jdbc.entity.Student;

public interface StudentRepository {
    Student findStudent(int id);

    void saveStudent(Student student);

    void updateCourseDetails(int studentid, String courseName);

    void deleteStudent(int studentid);
}
